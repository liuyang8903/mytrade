package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ec3 {
    private Interpolator c;
    fc3 d;
    private boolean e;
    private long b = -1;
    private final gc3 f = new a();
    final ArrayList a = new ArrayList();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends gc3 {
        private boolean a = false;
        private int b = 0;

        a() {
        }

        @Override // defpackage.fc3
        public void b(View view) {
            int i = this.b + 1;
            this.b = i;
            if (i == ec3.this.a.size()) {
                fc3 fc3Var = ec3.this.d;
                if (fc3Var != null) {
                    fc3Var.b(null);
                }
                d();
            }
        }

        @Override // defpackage.gc3, defpackage.fc3
        public void c(View view) {
            if (this.a) {
                return;
            }
            this.a = true;
            fc3 fc3Var = ec3.this.d;
            if (fc3Var != null) {
                fc3Var.c(null);
            }
        }

        void d() {
            this.b = 0;
            this.a = false;
            ec3.this.b();
        }
    }

    public void a() {
        if (this.e) {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((dc3) obj).c();
            }
            this.e = false;
        }
    }

    void b() {
        this.e = false;
    }

    public ec3 c(dc3 dc3Var) {
        if (!this.e) {
            this.a.add(dc3Var);
        }
        return this;
    }

    public ec3 d(dc3 dc3Var, dc3 dc3Var2) {
        this.a.add(dc3Var);
        dc3Var2.i(dc3Var.d());
        this.a.add(dc3Var2);
        return this;
    }

    public ec3 e(long j) {
        if (!this.e) {
            this.b = j;
        }
        return this;
    }

    public ec3 f(Interpolator interpolator) {
        if (!this.e) {
            this.c = interpolator;
        }
        return this;
    }

    public ec3 g(fc3 fc3Var) {
        if (!this.e) {
            this.d = fc3Var;
        }
        return this;
    }

    public void h() {
        if (this.e) {
            return;
        }
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            dc3 dc3Var = (dc3) obj;
            long j = this.b;
            if (j >= 0) {
                dc3Var.e(j);
            }
            Interpolator interpolator = this.c;
            if (interpolator != null) {
                dc3Var.f(interpolator);
            }
            if (this.d != null) {
                dc3Var.g(this.f);
            }
            dc3Var.k();
        }
        this.e = true;
    }
}
