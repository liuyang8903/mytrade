package defpackage;

import android.content.Context;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class dh0 {
    public static final a c = new a(null);
    private final Context a;
    private final Set b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    public dh0(Context context, n31 n31Var) {
        Set d;
        v11.e(context, "context");
        v11.e(n31Var, "journal");
        this.a = context;
        try {
            InputStream open = context.getAssets().open("lists/bad_domains.txt");
            try {
                List f = oo2.f(new InputStreamReader(open));
                v00.a(open, null);
                d = j10.t0(f);
            } finally {
            }
        } catch (Exception unused) {
            n31Var.a("EmailBlackList", "Can't load email black list.");
            d = sd2.d();
        }
        this.b = d;
    }

    public final boolean a(String str) {
        v11.e(str, "email");
        String b = b(str);
        if (b == null) {
            return false;
        }
        return this.b.contains(b);
    }

    public final String b(String str) {
        v11.e(str, "email");
        int M = yi2.M(str, "@", 0, false, 6, null);
        if (M == -1) {
            return null;
        }
        String substring = str.substring(M + 1);
        v11.d(substring, "substring(...)");
        return substring;
    }
}
