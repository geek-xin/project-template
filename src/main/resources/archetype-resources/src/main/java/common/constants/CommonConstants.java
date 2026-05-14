package ${package}.common.constants;

/**
 * 全局常量定义，集中管理项目中所有魔法值。
 *
 * @author geek
 * @version 1.0.0
 */
public final class CommonConstants {

    private CommonConstants() {
    }

    /** 默认分页页码。 */
    public static final int DEFAULT_PAGE = 1;

    /** 默认每页记录数。 */
    public static final int DEFAULT_SIZE = 20;

    /** 最大每页记录数。 */
    public static final int MAX_SIZE = 100;

    /** 逻辑删除：正常。 */
    public static final int NOT_DELETED = 0;

    /** 逻辑删除：已删除。 */
    public static final int IS_DELETED = 1;

    /** 最大重试次数。 */
    public static final int MAX_RETRY_COUNT = 3;

    /** Redis 过期时间：5分钟（秒）。 */
    public static final long TTL_5_MINUTES = 300L;

    /** Redis 过期时间：1小时（秒）。 */
    public static final long TTL_1_HOUR = 3600L;

    /** Redis 过期时间：1天（秒）。 */
    public static final long TTL_1_DAY = 86400L;
}
