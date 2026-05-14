package ${package}.common.result;

import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 分页响应体，用于列表接口返回分页数据。
 *
 * @param <T> 记录数据类型
 * @author geek
 * @version 1.0.0
 */
@Data
public class PageResult<T> implements Serializable {

    /** 当前页记录列表。 */
    private List<T> records;

    /** 总记录数。 */
    private long total;

    /** 当前页码（从 1 开始）。 */
    private int page;

    /** 每页记录数。 */
    private int size;

    /** 总页数。 */
    private int totalPages;

    private PageResult() {
    }

    /**
     * 从 MyBatis-Plus 分页对象构建 PageResult。
     *
     * @param page MyBatis-Plus 分页结果
     * @param <T>  记录类型
     * @return 分页响应体
     */
    public static <T> PageResult<T> of(IPage<T> page) {
        PageResult<T> result = new PageResult<>();
        result.records = page.getRecords();
        result.total = page.getTotal();
        result.page = (int) page.getCurrent();
        result.size = (int) page.getSize();
        result.totalPages = (int) page.getPages();
        return result;
    }
}
