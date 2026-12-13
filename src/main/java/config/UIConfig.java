package config;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources("classpath:config.properties")
public interface UIConfig extends Config {

    @Key("URL")
    String url();

    @Key("LOGIN")
    String login();

    @Key("PASSWORD")
    String password();

    @Key("TIMEOUT")
    Long timeout();

    @Key("PRODUCT_NAME_ADMIN")
    String product_name_admin();

    @Key("PRODUCT_NAME_TEST")
    String product_name_test();

    @Key("PRODUCT_NAME_REFRESH")
    String product_name_refresh();

    @Key("PRODUCT_NAME_EXPENSIVE")
    String product_name_expensive();

    @Key("PRODUCT_PRICE")
    String product_price();

    @Key("LOG_LEVEL")
    String log_level();

}