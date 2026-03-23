package defpackage;

import android.text.TextUtils;
import defpackage.n1;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.Settings;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class ug0 {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ej0.values().length];
            try {
                iArr[ej0.m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ej0.n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ej0.o.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    private final boolean a(sv2 sv2Var) {
        boolean a2 = Settings.a("Registration.FirstRun", true);
        boolean z = n1.w().Q() == n1.e.IDLE;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        return a2 && z && (r0 != null && r0.accountsTotal() == 0) && (sv2Var == null || (TextUtils.isEmpty(sv2Var.c) && (sv2Var.a > (-1L) ? 1 : (sv2Var.a == (-1L) ? 0 : -1)) != 0));
    }

    private final ej0 b() {
        ej0 ej0Var = ej0.m;
        int c = Settings.c("EULA.State", 0);
        return (c < 0 || c >= ej0.b().size()) ? ej0Var : (ej0) ej0.b().get(c);
    }

    public final void c(ej0 ej0Var) {
        v11.e(ej0Var, "step");
        Settings.o("EULA.State", ej0Var.ordinal());
    }

    public final boolean d(e62 e62Var, sv2 sv2Var) {
        v11.e(e62Var, "router");
        boolean a2 = a(sv2Var);
        if (a2) {
            int i = b.a[b().ordinal()];
            if (i == 1) {
                c(ej0.n);
                e62Var.d(R.id.content, R.id.nav_eula_dialog, null);
            } else {
                if (i == 2) {
                    e62Var.d(R.id.content, R.id.nav_eula_dialog, null);
                    return a2;
                }
                if (i == 3) {
                    e62Var.d(R.id.content, R.id.nav_open_account_dialog, null);
                    return a2;
                }
            }
        }
        return a2;
    }
}
