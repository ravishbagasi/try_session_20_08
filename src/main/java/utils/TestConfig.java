package utils;

public class TestConfig {
    private final String browser;
    private final String baseUrl;
    private final int timeout;
    private final boolean headless;

    private TestConfig(Builder builder) {
        this.browser = builder.browser;
        this.baseUrl = builder.baseUrl;
        this.timeout = builder.timeout;
        this.headless = builder.headless;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getBrowser() {
        return browser;
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    public int getTimeout() {
        return timeout;
    }

    public boolean isHeadless() {
        return headless;
    }

    public static class Builder {
        private String browser;
        private String baseUrl;
        private int timeout;
        private boolean headless;

        public Builder browser(String browser) {
            this.browser = browser;
            return this;
        }

        public Builder baseUrl(String baseUrl) {
            this.baseUrl = baseUrl;
            return this;
        }

        public Builder timeout(int timeout) {
            this.timeout = timeout;
            return this;
        }

        public Builder headless(boolean headless) {
            this.headless = headless;
            return this;
        }

        public TestConfig build() {
            return new TestConfig(this);
        }
    }
}
