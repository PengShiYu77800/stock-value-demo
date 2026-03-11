import java.io.FileWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ValueStockReporter {
    
    // 股票类
    static class Stock {
        String code;
        String name;
        double pe;      // 市盈率
        double divYield; // 股息率
        
        Stock(String code, String name, double pe, double divYield) {
            this.code = code;
            this.name = name;
            this.pe = pe;
            this.divYield = divYield;
        }
    }
    
    public static void main(String[] args) {
        try {
            // 1. 模拟数据
            List<Stock> stocks = new ArrayList<>();
            stocks.add(new Stock("000001", "平安银行", 8.5, 0.045));
            stocks.add(new Stock("000002", "万科A", 7.2, 0.052));
            stocks.add(new Stock("600036", "招商银行", 9.1, 0.038));
            stocks.add(new Stock("601318", "中国平安", 8.8, 0.042));
            stocks.add(new Stock("000333", "美的集团", 12.3, 0.031));
            stocks.add(new Stock("600887", "伊利股份", 14.2, 0.028));
            stocks.add(new Stock("000858", "五粮液", 13.5, 0.022));
            
            // 2. 筛选 PE < 15 的股票
            List<Stock> filtered = new ArrayList<>();
            for (Stock s : stocks) {
                if (s.pe < 15) {
                    filtered.add(s);
                }
            }
            
            // 3. 按股息率排序（冒泡排序）
            for (int i = 0; i < filtered.size() - 1; i++) {
                for (int j = 0; j < filtered.size() - i - 1; j++) {
                    if (filtered.get(j).divYield < filtered.get(j + 1).divYield) {
                        Stock temp = filtered.get(j);
                        filtered.set(j, filtered.get(j + 1));
                        filtered.set(j + 1, temp);
                    }
                }
            }
            
            // 4. 只取前5只
            int limit = 5;
            if (filtered.size() > limit) {
                filtered = filtered.subList(0, limit);
            }
            
            // 5. 生成文件名
            String dateStr = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            String filename = "value_stocks_" + dateStr + ".csv";
            
            // 6. 写入CSV文件
            try (FileWriter writer = new FileWriter(filename)) {
                writer.write("股票代码,股票名称,市盈率,股息率(%)\n");
                for (Stock s : filtered) {
                    writer.write(String.format("%s,%s,%.2f,%.2f%%\n",
                        s.code, s.name, s.pe, s.divYield * 100));
                }
            }
            
            System.out.println("报告生成成功：" + filename);
            System.out.println("共筛选出 " + filtered.size() + " 只股票");
            for (Stock s : filtered) {
                System.out.println(s.code + " " + s.name + " PE:" + s.pe + " 股息率:" + (s.divYield*100) + "%");
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
