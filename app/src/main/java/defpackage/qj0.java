package defpackage;

import android.content.Context;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class qj0 {
    public static final a c = new a(null);
    private final Context a;
    private final Set b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    public qj0(Context context, h81 h81Var) {
        Set d;
        k61.e(context, "context");
        k61.e(h81Var, "journal");
        this.a = context;
        try {
            InputStream open = context.getAssets().open("lists/bad_domains.txt");
            try {
                List f = s03.f(new InputStreamReader(open));
                q10.a(open, null);
                d = j20.A0(f);
            } finally {
            }
        } catch (Exception unused) {
            h81Var.a("EmailBlackList", "Can't load email black list.");
            d = uo2.d();
        }
        this.b = d;
    }

    public final boolean a(String str) {
        k61.e(str, "email");
        String b = b(str);
        if (b == null) {
            return false;
        }
        return this.b.contains(b);
    }

    public final String b(String str) {
        k61.e(str, "email");
        int U = vu2.U(str, "@", 0, false, 6, null);
        if (U == -1) {
            return null;
        }
        String substring = str.substring(U + 1);
        k61.d(substring, "substring(...)");
        return substring;
    }
}
