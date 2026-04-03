package cn.example.adapter.mybatis.dal.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.autoconfigure.ConfigurationCustomizer;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan("cn.example.adapter.mybatis.**.mapper") // 扫描所有业务模块的 Mapper
public class DalMybatisAutoConfiguration {

    /**
     * 添加 MyBatis Plus 插件
     */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        // 1. 分页插件 (必须指定数据库类型)
        // 如果你的项目可能换数据库，这里可以用 DbType.getDbType("mysql") 或从配置读取
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
        // 2. 如果需要防全表更新插件、乐观锁插件，也在这里添加
        // 防全表更新与删除插件（生产环境必备，防止误删全表）
        // interceptor.addInnerInterceptor(new BlockAttackInnerInterceptor());
        // 乐观锁插件（配合 Entity 上的 @Version 使用）
        // interceptor.addInnerInterceptor(new OptimisticLockerInnerInterceptor());

        return interceptor;
    }

    // 配置 SqlSessionFactory 的通用属性
    @Bean
    public ConfigurationCustomizer configurationCustomizer() {
        return configuration -> {
            configuration.setMapUnderscoreToCamelCase(true); // 开启驼峰转下划线
        };
    }
}
