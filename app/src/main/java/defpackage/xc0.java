package defpackage;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class xc0 {
    private static final Map a;
    private static Set b;

    static {
        HashMap hashMap = new HashMap();
        a = hashMap;
        hashMap.put("nav_accounts", Integer.valueOf(R.id.nav_accounts));
        hashMap.put("nav_quotes", Integer.valueOf(R.id.nav_quotes));
        hashMap.put("nav_chart", Integer.valueOf(R.id.nav_chart));
        hashMap.put("nav_trade", Integer.valueOf(R.id.nav_trade));
        hashMap.put("nav_history", Integer.valueOf(R.id.nav_history));
        hashMap.put("nav_chat_dialogs_mt5", Integer.valueOf(R.id.nav_chat_dialogs_mt5));
        hashMap.put("nav_news", Integer.valueOf(R.id.nav_news));
        hashMap.put("nav_mailbox", Integer.valueOf(R.id.nav_mailbox));
        hashMap.put("nav_journal", Integer.valueOf(R.id.nav_journal));
        hashMap.put("nav_settings", Integer.valueOf(R.id.nav_settings));
        hashMap.put("nav_about", Integer.valueOf(R.id.nav_about));
        hashMap.put("nav_tablet_quotes", Integer.valueOf(R.id.nav_tablet_quotes));
        hashMap.put("nav_tablet_news", Integer.valueOf(R.id.nav_tablet_news));
        hashMap.put("nav_tablet_mailbox", Integer.valueOf(R.id.nav_tablet_mailbox));
        hashMap.put("nav_tablet_channels", Integer.valueOf(R.id.nav_tablet_channels));
        hashMap.put("nav_tablet_accounts", Integer.valueOf(R.id.nav_tablet_accounts));
        hashMap.put("nav_view_mail", Integer.valueOf(R.id.nav_view_mail));
        hashMap.put("nav_news_view", Integer.valueOf(R.id.nav_news_view));
        hashMap.put("nav_chat_messages", Integer.valueOf(R.id.nav_chat_messages));
        hashMap.put("nav_push_messages", Integer.valueOf(R.id.nav_push_messages));
        hashMap.put("nav_contact_dev", Integer.valueOf(R.id.nav_contact_dev));
        hashMap.put("nav_stub", Integer.valueOf(R.id.nav_stub));
        hashMap.put("nav_account_details", Integer.valueOf(R.id.nav_account_details));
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
        return b;
    }

    private static boolean d(int i) {
        switch (i) {
            case R.id.nav_account_details /* 2131362617 */:
            case R.id.nav_chart /* 2131362625 */:
            case R.id.nav_chat_messages /* 2131362635 */:
            case R.id.nav_contact_dev /* 2131362641 */:
            case R.id.nav_journal /* 2131362652 */:
            case R.id.nav_news_view /* 2131362658 */:
            case R.id.nav_push_messages /* 2131362670 */:
            case R.id.nav_settings /* 2131362677 */:
            case R.id.nav_stub /* 2131362678 */:
            case R.id.nav_view_mail /* 2131362688 */:
                return true;
            default:
                return false;
        }
    }

    private static boolean e(int i) {
        switch (i) {
            case R.id.nav_about /* 2131362616 */:
            case R.id.nav_accounts /* 2131362620 */:
            case R.id.nav_chart /* 2131362625 */:
            case R.id.nav_chat_dialogs_mt5 /* 2131362632 */:
            case R.id.nav_history /* 2131362645 */:
            case R.id.nav_journal /* 2131362652 */:
            case R.id.nav_quotes /* 2131362671 */:
            case R.id.nav_settings /* 2131362677 */:
                return true;
            default:
                switch (i) {
                    case R.id.nav_mailbox /* 2131362655 */:
                    case R.id.nav_news /* 2131362656 */:
                        return true;
                    default:
                        switch (i) {
                            case R.id.nav_tablet_accounts /* 2131362682 */:
                            case R.id.nav_tablet_channels /* 2131362683 */:
                            case R.id.nav_tablet_mailbox /* 2131362684 */:
                            case R.id.nav_tablet_news /* 2131362685 */:
                            case R.id.nav_tablet_quotes /* 2131362686 */:
                            case R.id.nav_trade /* 2131362687 */:
                                return true;
                            default:
                                return false;
                        }
                }
        }
    }

    public static boolean f(int i, int i2) {
        if (g(i, i2)) {
            return true;
        }
        return i == R.id.content && i2 == R.id.nav_order_send;
    }

    public static boolean g(int i, int i2) {
        if (i == R.id.content) {
            return e(i2);
        }
        if (i != R.id.content_right) {
            return false;
        }
        return d(i2);
    }

    public static void h(Set set) {
        b = set;
    }
}
