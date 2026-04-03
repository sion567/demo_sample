package com.example.demo.dto;

/**

 分页响应封装类

 用于包装分页查询结果
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PageResponse<T> {
    // 数据列表
    private List<T> records;

    // 总记录数
    private long total;

    // 当前页码
    private int current;

    // 每页大小
    private int size;

    // 总页数
    private int pages;

    public PageResponse() {}

    public PageResponse(List<T> records, long total, int current, int size) {
        this.records = records;
        this.total = total;
        this.current = current;
        this.size = size;
        this.pages = (int) Math.ceil((double) total / size);
    }

    // Getters and Setters
    public List<T> getRecords() {
        return records;
    }

    public void setRecords(List<T> records) {
        this.records = records;
    }

    public long getTotal() {
        return total;
    }

    public void setTotal(long total) {
        this.total = total;
    }

    public int getCurrent() {
        return current;
    }

    public void setCurrent(int current) {
        this.current = current;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    @Override
    public String toString() {
        return "PageResponse{" +
                "records=" + records +
                ", total=" + total +
                ", current=" + current +
                ", size=" + size +
                ", pages=" + pages +
                '}';
    }
