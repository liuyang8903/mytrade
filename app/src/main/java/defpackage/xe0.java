package defpackage;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class xe0 {
    private static final Map a;
    private static final Map b;
    private static final Map c;
    private static Set d;

    static {
        HashMap hashMap = new HashMap();
        a = hashMap;
        HashMap hashMap2 = new HashMap();
        b = hashMap2;
        HashMap hashMap3 = new HashMap();
        c = hashMap3;
        hashMap2.put("nav_accounts", Integer.valueOf(R.id.nav_accounts));
        hashMap2.put("nav_quotes", Integer.valueOf(R.id.nav_quotes));
        hashMap2.put("nav_chart", Integer.valueOf(R.id.nav_chart));
        hashMap2.put("nav_trade", Integer.valueOf(R.id.nav_trade));
        hashMap2.put("nav_history", Integer.valueOf(R.id.nav_history));
        hashMap2.put("nav_chat_dialogs_mt5", Integer.valueOf(R.id.nav_chat_dialogs_mt5));
        hashMap2.put("nav_news", Integer.valueOf(R.id.nav_news));
        hashMap2.put("nav_mailbox", Integer.valueOf(R.id.nav_mailbox));
        hashMap2.put("nav_journal", Integer.valueOf(R.id.nav_journal));
        hashMap2.put("nav_settings", Integer.valueOf(R.id.nav_settings));
        hashMap2.put("nav_about", Integer.valueOf(R.id.nav_about));
        hashMap2.put("nav_view_mail", Integer.valueOf(R.id.nav_view_mail));
        hashMap2.put("nav_news_view", Integer.valueOf(R.id.nav_news_view));
        hashMap2.put("nav_chat_messages", Integer.valueOf(R.id.nav_chat_messages));
        hashMap2.put("nav_push_messages", Integer.valueOf(R.id.nav_push_messages));
        hashMap2.put("nav_contact_dev", Integer.valueOf(R.id.nav_contact_dev));
        hashMap2.put("nav_stub", Integer.valueOf(R.id.nav_stub));
        hashMap2.put("nav_account_details", Integer.valueOf(R.id.nav_account_details));
        hashMap3.put("nav_tablet_quotes", Integer.valueOf(R.id.nav_tablet_quotes));
        hashMap3.put("nav_tablet_news", Integer.valueOf(R.id.nav_tablet_news));
        hashMap3.put("nav_tablet_mailbox", Integer.valueOf(R.id.nav_tablet_mailbox));
        hashMap3.put("nav_tablet_channels", Integer.valueOf(R.id.nav_tablet_channels));
        hashMap3.put("nav_tablet_accounts", Integer.valueOf(R.id.nav_tablet_accounts));
        hashMap.putAll(hashMap2);
        hashMap.putAll(hashMap3);
    }

    public static Integer a(String str) {
        return (Integer) a.get(str);
    }

    public static String b(int i) {
        for (Map.Entry entry : a.entrySet()) {
            if (((Integer) entry.getValue()).intValue() == i) {
                return (String) entry.getKey();
            }
        }
        return null;
    }

    public static Set c() {
        return d;
    }

    private static boolean d(int i) {
        switch (i) {
            case R.id.nav_account_details /* 2131362647 */:
            case R.id.nav_chart /* 2131362655 */:
            case R.id.nav_chat_messages /* 2131362665 */:
            case R.id.nav_contact_dev /* 2131362671 */:
            case R.id.nav_journal /* 2131362682 */:
            case R.id.nav_news_view /* 2131362688 */:
            case R.id.nav_push_messages /* 2131362700 */:
            case R.id.nav_settings /* 2131362707 */:
            case R.id.nav_stub /* 2131362708 */:
            case R.id.nav_view_mail /* 2131362718 */:
                return true;
            default:
                return false;
        }
    }

    private static boolean e(int i) {
        switch (i) {
            case R.id.nav_about /* 2131362646 */:
            case R.id.nav_accounts /* 2131362650 */:
            case R.id.nav_chart /* 2131362655 */:
            case R.id.nav_chat_dialogs_mt5 /* 2131362662 */:
            case R.id.nav_history /* 2131362675 */:
            case R.id.nav_journal /* 2131362682 */:
            case R.id.nav_quotes /* 2131362701 */:
            case R.id.nav_settings /* 2131362707 */:
                return true;
            default:
                switch (i) {
                    case R.id.nav_mailbox /* 2131362685 */:
                    case R.id.nav_news /* 2131362686 */:
                        return true;
                    default:
                        switch (i) {
                            case R.id.nav_tablet_accounts /* 2131362712 */:
                            case R.id.nav_tablet_channels /* 2131362713 */:
                            case R.id.nav_tablet_mailbox /* 2131362714 */:
                            case R.id.nav_tablet_news /* 2131362715 */:
                            case R.id.nav_tablet_quotes /* 2131362716 */:
                            case R.id.nav_trade /* 2131362717 */:
                                return true;
                            default:
                                return false;
                        }
                }
        }
    }

    public static boolean f(int i, int i2) {
        if (i(i, i2)) {
            return true;
        }
        return i == R.id.content && i2 == R.id.nav_order_send;
    }

    public static boolean g(String str) {
        return b.containsKey(str);
    }

    public static boolean h(String str) {
        return c.containsKey(str);
    }

    public static boolean i(int i, int i2) {
        if (i == R.id.content) {
            return e(i2);
        }
        if (i != R.id.content_right) {
            return false;
        }
        return d(i2);
    }

    public static void j(Set set) {
        d = set;
    }
}
