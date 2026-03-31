package defpackage;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class tj0 {
    private static final Pattern b = Pattern.compile("[a-zA-Z0-9\\+\\._%\\-\\+]{1,256}@[a-zA-Z0-9][a-zA-Z0-9\\-]{0,64}(\\.[a-zA-Z0-9][a-zA-Z0-9\\-]{0,25})+");
    private final qj0 a;

    public tj0(qj0 qj0Var) {
        this.a = qj0Var;
    }

    private boolean a(String str) {
        return str.length() > 8;
    }

    private boolean b(String str) {
        return b.matcher(str).matches();
    }

    public sj0 c(String str) {
        if (TextUtils.isEmpty(str)) {
            return sj0.ERR_EMPTY;
        }
        if (!a(str)) {
            return sj0.ERR_LENGTH_MIN;
        }
        qj0 qj0Var = this.a;
        return (qj0Var == null || !qj0Var.a(str)) ? !b(str) ? sj0.ERR_NOT_MATCH_PATTERN : sj0.VALID : sj0.ERR_FAKE_EMAIL;
    }
}
