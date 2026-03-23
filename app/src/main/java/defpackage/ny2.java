package defpackage;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ny2 {
    private Interpolator c;
    oy2 d;
    private boolean e;
    private long b = -1;
    private final py2 f = new a();
    final ArrayList a = new ArrayList();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends py2 {
        private boolean a = false;
        private int b = 0;

        a() {
        }

        @Override // defpackage.oy2
        public void b(View view) {
            int i = this.b + 1;
            this.b = i;
            if (i == ny2.this.a.size()) {
                oy2 oy2Var = ny2.this.d;
                if (oy2Var != null) {
                    oy2Var.b(null);
                }
                d();
            }
        }

        @Override // defpackage.py2, defpackage.oy2
        public void c(View view) {
            if (this.a) {
                return;
            }
            this.a = true;
            oy2 oy2Var = ny2.this.d;
            if (oy2Var != null) {
                oy2Var.c(null);
            }
        }

        void d() {
            this.b = 0;
            this.a = false;
            ny2.this.b();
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
                ((my2) obj).c();
            }
            this.e = false;
        }
    }

    void b() {
        this.e = false;
    }

    public ny2 c(my2 my2Var) {
        if (!this.e) {
            this.a.add(my2Var);
        }
        return this;
    }

    public ny2 d(my2 my2Var, my2 my2Var2) {
        this.a.add(my2Var);
        my2Var2.i(my2Var.d());
        this.a.add(my2Var2);
        return this;
    }

    public ny2 e(long j) {
        if (!this.e) {
            this.b = j;
        }
        return this;
    }

    public ny2 f(Interpolator interpolator) {
        if (!this.e) {
            this.c = interpolator;
        }
        return this;
    }

    public ny2 g(oy2 oy2Var) {
        if (!this.e) {
            this.d = oy2Var;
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
            my2 my2Var = (my2) obj;
            long j = this.b;
            if (j >= 0) {
                my2Var.e(j);
            }
            Interpolator interpolator = this.c;
            if (interpolator != null) {
                my2Var.f(interpolator);
            }
            if (this.d != null) {
                my2Var.g(this.f);
            }
            my2Var.k();
        }
        this.e = true;
    }
}
