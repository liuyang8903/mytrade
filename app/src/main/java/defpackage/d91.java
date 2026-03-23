package defpackage;

import android.util.Log;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class d91 implements hm0 {
    public static final a b = new a(null);
    private final boolean a;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    public d91(boolean z) {
        this.a = z;
    }

    @Override // defpackage.hm0
    public void a(String str, Object... objArr) {
        v11.e(str, "format");
        v11.e(objArr, "args");
        if (this.a) {
            qi2 qi2Var = qi2.a;
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            String format = String.format(str, Arrays.copyOf(copyOf, copyOf.length));
            v11.d(format, "format(...)");
            Log.e("Finteza", format);
        }
    }

    @Override // defpackage.hm0
    public void b(String str, Object... objArr) {
        v11.e(str, "format");
        v11.e(objArr, "args");
        if (this.a) {
            qi2 qi2Var = qi2.a;
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            String format = String.format(str, Arrays.copyOf(copyOf, copyOf.length));
            v11.d(format, "format(...)");
            Log.i("Finteza", format);
        }
    }

    @Override // defpackage.hm0
    public void c(Throwable th, String str, Object... objArr) {
        v11.e(th, "throwable");
        v11.e(str, "format");
        v11.e(objArr, "args");
        if (this.a) {
            qi2 qi2Var = qi2.a;
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            String format = String.format(str, Arrays.copyOf(copyOf, copyOf.length));
            v11.d(format, "format(...)");
            Log.e("Finteza", format, th);
        }
    }
}
