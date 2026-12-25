public class RowData {
    public static void main(String[] args) throws Exception {
        var rows = javax.sql.rowset.RowSetProvider.newFactory().createCachedRowSet();
        try (rows) {
            var meta = new javax.sql.rowset.RowSetMetaDataImpl();
            meta.setColumnCount(1); meta.setColumnType(1, java.sql.Types.INTEGER);
            meta.setColumnName(1, "qty"); rows.setMetaData(meta);
            rows.moveToInsertRow(); rows.updateInt(1, 7); rows.insertRow();
            rows.moveToCurrentRow(); rows.beforeFirst();
            while (rows.next()) System.out.println(rows.getInt(1));
        }
    }
}
