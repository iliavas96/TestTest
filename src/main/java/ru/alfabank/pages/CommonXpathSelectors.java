package ru.alfabank.pages;

public class CommonXpathSelectors {

    public static class ChatList {

        public static final String LEFT_ARROW = "//div[contains(@class,'tabs__primary')]/button[1]";
        public static final String RIGHT_ARROW = "//div[contains(@class,'tabs__primary')]/button[2]";
        public static final String PINE_ICON = ".//div[contains(@data-test-id,'Chat:Preview:Pinned')]";
        public static final String CHAT_CONTAINER = "//button[contains(@data-test-id,'ClickToAction:PinnedMessage')]";
        public static final String CHAT_CONTAINER_WITH_TEXT = "//button[contains(@data-test-id,'ClickToAction')][.//span[contains(@data-test-id,'Chat:Preview:Name')and normalize-space(text())='%s']]";
    }
}
