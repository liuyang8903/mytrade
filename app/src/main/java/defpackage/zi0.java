package defpackage;

import android.text.TextUtils;
import defpackage.g1;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.Settings;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class zi0 {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[rl0.values().length];
            try {
                iArr[rl0.m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[rl0.n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[rl0.o.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    private final boolean a(i93 i93Var) {
        boolean a2 = Settings.a("Registration.FirstRun", true);
        boolean z = g1.w().Q() == g1.e.IDLE;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        return a2 && z && (r0 != null && r0.accountsTotal() == 0) && (i93Var == null || (TextUtils.isEmpty(i93Var.c) && (i93Var.a > (-1L) ? 1 : (i93Var.a == (-1L) ? 0 : -1)) != 0));
    }

    private final rl0 b() {
        rl0 rl0Var = rl0.m;
        int c = Settings.c("EULA.State", 0);
        return (c < 0 || c >= rl0.e().size()) ? rl0Var : (rl0) rl0.e().get(c);
    }

    public final void c(rl0 rl0Var) {
        k61.e(rl0Var, "step");
        Settings.o("EULA.State", rl0Var.ordinal());
    }

    public final boolean d(jg2 jg2Var, i93 i93Var) {
        k61.e(jg2Var, "router");
        boolean a2 = a(i93Var);
        if (a2) {
            int i = b.a[b().ordinal()];
            if (i == 1) {
                c(rl0.n);
                jg2Var.d(R.id.content, R.id.nav_eula_dialog, null);
            } else {
                if (i == 2) {
                    jg2Var.d(R.id.content, R.id.nav_eula_dialog, null);
                    return a2;
                }
                if (i == 3) {
                    jg2Var.d(R.id.content, R.id.nav_open_account_dialog, null);
                    return a2;
                }
            }
        }
        return a2;
    }
}
