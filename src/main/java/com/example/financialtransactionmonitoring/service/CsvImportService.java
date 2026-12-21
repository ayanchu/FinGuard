package com.example.financialtransactionmonitoring.service;

import com.example.financialtransactionmonitoring.dto.ImportResponseDto;
import com.example.financialtransactionmonitoring.dto.TransactionCsvDto;
import com.example.financialtransactionmonitoring.entity.Transaction;
import com.example.financialtransactionmonitoring.enums.ImportStatus;
import com.example.financialtransactionmonitoring.mapper.TransactionMapper;
import com.example.financialtransactionmonitoring.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.Reader;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

@Service
public class CsvImportService {
    private final TransactionMapper mapper;
    private final TransactionRepository repository;

    public CsvImportService(TransactionMapper mapper, TransactionRepository repository) {
        this.mapper = mapper;
        this.repository = repository;
    }


    public ImportResponseDto readCsv(Integer limit) throws IOException {
        if(limit <= 0 || limit == null){
            throw new IllegalArgumentException("Limit must be positive");
        }

        String filename = "./transferDataSet.csv";
        long start = System.nanoTime();
        Transaction transaction;
        ImportStatus status;

        long totalRecords = 0;
        long importedRecords = 0;
        long failedRecords = 0;
        long skippedRecords = 0;

        List<Transaction> batch = new ArrayList<>();
        final int batchSize = 1000;

        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .get();

        try (
                Reader reader = Files.newBufferedReader(Path.of(filename));
                CSVParser parser = format.parse(reader);
            ){
            for (CSVRecord record : parser) {
                if (totalRecords >= limit) break;
                totalRecords++;

                try {
                    Integer step = Integer.parseInt(record.get("step"));
                    String type = record.get("type");
                    BigDecimal amount = new BigDecimal(record.get("amount"));
                    String nameOrig = record.get("nameOrig");
                    BigDecimal oldBalanceOrig = new BigDecimal(record.get("oldbalanceOrg"));
                    BigDecimal newBalanceOrig = new BigDecimal(record.get("newbalanceOrig"));
                    String nameDest = record.get("nameDest");
                    BigDecimal oldBalanceDest = new BigDecimal(record.get("oldbalanceDest"));
                    BigDecimal newBalanceDest = new BigDecimal(record.get("newbalanceDest"));
                    Integer isFraud = Integer.parseInt(record.get("isFraud"));
                    Integer isFlaggedFraud = Integer.parseInt(record.get("isFlaggedFraud"));
                    TransactionCsvDto csvDto = new TransactionCsvDto(
                            step, type, amount, nameOrig, oldBalanceOrig, newBalanceOrig, nameDest, oldBalanceDest, newBalanceDest, isFraud, isFlaggedFraud
                    );

                    transaction = mapper.fromCsv(csvDto);
                    transaction.setSourceFileId("paysim-v1");
                    transaction.setSourceRowNumber(record.getRecordNumber());

                } catch (IllegalArgumentException ex) {
                    failedRecords++;
                    System.err.println(
                            "Invalid record: " + record.getRecordNumber()
                                    + " - " + ex.getMessage()
                    );
                    continue;
                }
                if(repository.existsBySourceFileIdAndSourceRowNumber(
                        transaction.getSourceFileId(),
                        transaction.getSourceRowNumber())
                ){
                    skippedRecords++;
                    continue;
                }

                batch.add(transaction);

                if(batch.size() >= batchSize)
                {
                    repository.saveAll(batch);
                    importedRecords += batch.size();
                    batch.clear();
                }
            }
        }

        if(!batch.isEmpty())
        {
            repository.saveAll(batch);
            importedRecords += batch.size();
            batch.clear();
        }

        long durationMs = (System.nanoTime() - start) / 1_000_000;


        if (failedRecords == 0) {
            status = ImportStatus.COMPLETED;
        } else if (importedRecords == 0) {
            status = ImportStatus.FAILED;
        } else {
            status = ImportStatus.COMPLETED_WITH_ERRORS;
        }


        return new ImportResponseDto(
                filename,
                totalRecords,
                importedRecords,
                failedRecords,
                skippedRecords,
                durationMs,
                status
        );
    }

}
