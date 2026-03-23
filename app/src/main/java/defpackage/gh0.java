package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class gh0 {
    private static final Pattern b = Pattern.compile("[a-zA-Z0-9\\+\\._%\\-\\+]{1,256}@[a-zA-Z0-9][a-zA-Z0-9\\-]{0,64}(\\.[a-zA-Z0-9][a-zA-Z0-9\\-]{0,25})+");
    private final dh0 a;

    public gh0(dh0 dh0Var) {
        this.a = dh0Var;
    }

    private boolean a(String str) {
        return str.length() > 8;
    }

    private boolean b(String str) {
        return b.matcher(str).matches();
    }

    public fh0 c(String str) {
        if (TextUtils.isEmpty(str)) {
            return fh0.ERR_EMPTY;
        }
        if (!a(str)) {
            return fh0.ERR_LENGTH_MIN;
        }
        dh0 dh0Var = this.a;
        return (dh0Var == null || !dh0Var.a(str)) ? !b(str) ? fh0.ERR_NOT_MATCH_PATTERN : fh0.VALID : fh0.ERR_FAKE_EMAIL;
    }
}
