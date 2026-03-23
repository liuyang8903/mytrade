package defpackage;

import java.util.HashMap;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class n00 {
    private static final HashMap a;

    static {
        HashMap hashMap = new HashMap();
        a = hashMap;
        hashMap.put(2, Integer.valueOf(R.string.request_common_error));
        hashMap.put(3, Integer.valueOf(R.string.request_invalid));
        hashMap.put(6, Integer.valueOf(R.string.request_no_connection));
        hashMap.put(9, Integer.valueOf(R.string.ret_auth_account_disabled));
        hashMap.put(4, Integer.valueOf(R.string.ret_auth_server_busy));
        hashMap.put(14, Integer.valueOf(R.string.ret_auth_otp_invalid));
        hashMap.put(13, Integer.valueOf(R.string.ret_auth_otp_need_secret));
    }

    public static int a(int i) {
        Integer num = (Integer) a.get(Integer.valueOf(i));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }
}
