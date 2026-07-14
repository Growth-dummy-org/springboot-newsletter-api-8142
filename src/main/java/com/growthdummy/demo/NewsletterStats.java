package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 1). */
public final class NewsletterStats {

    private NewsletterStats() {
    }

    public static int count(List<Newsletter> items) {
        return items == null ? 0 : items.size();
    }
}
