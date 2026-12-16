package com.example.demo.service;

import com.example.demo.entity.GPUser;
import com.example.demo.repository.GPUserRepository;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Service
public class GPUserExcelService {

    private final GPUserRepository gpUserRepository;

    public GPUserExcelService(GPUserRepository gpUserRepository) {
        this.gpUserRepository = gpUserRepository;
    }

    public byte[] exportUsersToExcel() throws IOException {

        List<GPUser> users = gpUserRepository.findAll();

        try (Workbook workbook = new XSSFWorkbook();
             ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {

            Sheet sheet = workbook.createSheet("GP Users");

            String[] columns = {
                "Sr No.",
                "Name",
                "Client IP",
                "Position",
                "Staff ID",
                "Department",
                "Application",
                "Environment",
                "Duration Type",
                "User Type",
                "Email",
                "Active Status",
                "Start Date",
                "End Date",
                "Dept Head Approve",
                "IT Head Approve"
            };

            // Header style
            CellStyle headerStyle = workbook.createCellStyle();
            Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerStyle.setFont(headerFont);

            Row headerRow = sheet.createRow(0);

            for (int i = 0; i < columns.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(columns[i]);
                cell.setCellStyle(headerStyle);
            }

            // Data rows
            int rowNum = 1;

            for (GPUser user : users) {

                Row row = sheet.createRow(rowNum);

                row.createCell(0).setCellValue(rowNum);
                row.createCell(1).setCellValue(user.getName());
                row.createCell(2).setCellValue(user.getClientIp());
                row.createCell(3).setCellValue(
                        user.getPosition().getName());
                row.createCell(4).setCellValue(user.getStaffId());
                row.createCell(5).setCellValue(
                        user.getDepartment().getName());
                row.createCell(6).setCellValue(
                        user.getApplication().getName());
                row.createCell(7).setCellValue(
                        user.getEnvironment().getName());
                row.createCell(8).setCellValue(
                        user.getDurationType().getName());
                row.createCell(9).setCellValue(
                        user.getUserType().getName());
                row.createCell(10).setCellValue(user.getEmail());
                row.createCell(11).setCellValue(
                        user.getActiveStatus().getName());

                row.createCell(12).setCellValue(
                        user.getStartDate() != null
                                ? user.getStartDate().toString() : "");

                row.createCell(13).setCellValue(
                        user.getEndDate() != null
                                ? user.getEndDate().toString() : "");

                row.createCell(14).setCellValue(
                        user.getDeptHeadApprove());
                row.createCell(15).setCellValue(
                        user.getItHeadApprove());

                rowNum++;
            }

            // Auto-size columns
            for (int i = 0; i < columns.length; i++) {
                sheet.autoSizeColumn(i);
            }

            workbook.write(outputStream);

            return outputStream.toByteArray();
        }
    }
}