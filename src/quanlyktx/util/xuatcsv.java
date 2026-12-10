package quanlyktx.util;

import javax.swing.*;
import javax.swing.table.TableModel;
import java.io.*;
import java.nio.charset.StandardCharsets;

public class xuatcsv {
    public static void xuatbang(JTable table, File file)
            throws IOException {
        TableModel tm = table.getModel();
        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(file, StandardCharsets.UTF_8))) {
            bw.write('\uFEFF'); // UTF-8 BOM để mở bằng Excel không lỗi font tiếng Việt

            // Ghi dòng tiêu đề cột
            for (int c = 0; c < tm.getColumnCount(); c++) {
                if (c > 0) bw.write(",");
                bw.write(thoatcsv(tm.getColumnName(c)));
            }
            bw.newLine();

            // Ghi từng dòng dữ liệu
            for (int r = 0; r < tm.getRowCount(); r++) {
                for (int c = 0; c < tm.getColumnCount(); c++)
                {
                    if (c > 0) bw.write(",");
                    Object val = tm.getValueAt(r, c);
                    bw.write(thoatcsv(val == null ? "" :
                            val.toString()));
                }
                bw.newLine();
            }
        }
    }

    private static String thoatcsv(String s) {
        String clean = s.replace("\"", "\"\"");
        if (clean.contains(",") || clean.contains("\"") ||
                clean.contains("\n")) {
            return "\"" + clean + "\"";
        }
        return clean;
    }
}
