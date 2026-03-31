package defpackage;

import android.util.Log;
import java.util.Arrays;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class fe1 implements sp0 {
    public static final a b = new a(null);
    private final boolean a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    public fe1(boolean z) {
        this.a = z;
    }

    @Override // defpackage.sp0
    public void a(String str, Object... objArr) {
        k61.e(str, "format");
        k61.e(objArr, "args");
        if (this.a) {
            nu2 nu2Var = nu2.a;
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            String format = String.format(str, Arrays.copyOf(copyOf, copyOf.length));
            k61.d(format, "format(...)");
            Log.e("Finteza", format);
        }
    }

    @Override // defpackage.sp0
    public void b(String str, Object... objArr) {
        k61.e(str, "format");
        k61.e(objArr, "args");
        if (this.a) {
            nu2 nu2Var = nu2.a;
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            String format = String.format(str, Arrays.copyOf(copyOf, copyOf.length));
            k61.d(format, "format(...)");
            Log.i("Finteza", format);
        }
    }

    @Override // defpackage.sp0
    public void c(Throwable th, String str, Object... objArr) {
        k61.e(th, "throwable");
        k61.e(str, "format");
        k61.e(objArr, "args");
        if (this.a) {
            nu2 nu2Var = nu2.a;
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            String format = String.format(str, Arrays.copyOf(copyOf, copyOf.length));
            k61.d(format, "format(...)");
            Log.e("Finteza", format, th);
        }
    }
}
