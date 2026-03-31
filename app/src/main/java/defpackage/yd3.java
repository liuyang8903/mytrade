package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class yd3 {
    static int g;
    int b;
    int d;
    ArrayList a = new ArrayList();
    boolean c = false;
    ArrayList e = null;
    private int f = -1;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a {
        WeakReference a;
        int b;
        int c;
        int d;
        int e;
        int f;
        int g;

        public a(v60 v60Var, xb1 xb1Var, int i) {
            this.a = new WeakReference(v60Var);
            this.b = xb1Var.x(v60Var.P);
            this.c = xb1Var.x(v60Var.Q);
            this.d = xb1Var.x(v60Var.R);
            this.e = xb1Var.x(v60Var.S);
            this.f = xb1Var.x(v60Var.T);
            this.g = i;
        }
    }

    public yd3(int i) {
        int i2 = g;
        g = i2 + 1;
        this.b = i2;
        this.d = i;
    }

    private String e() {
        int i = this.d;
        return i == 0 ? "Horizontal" : i == 1 ? "Vertical" : i == 2 ? "Both" : "Unknown";
    }

    private int j(xb1 xb1Var, ArrayList arrayList, int i) {
        int x;
        int x2;
        w60 w60Var = (w60) ((v60) arrayList.get(0)).L();
        xb1Var.D();
        w60Var.g(xb1Var, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((v60) arrayList.get(i2)).g(xb1Var, false);
        }
        if (i == 0 && w60Var.e1 > 0) {
            zj.b(w60Var, xb1Var, arrayList, 0);
        }
        if (i == 1 && w60Var.f1 > 0) {
            zj.b(w60Var, xb1Var, arrayList, 1);
        }
        try {
            xb1Var.z();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.e = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            this.e.add(new a((v60) arrayList.get(i3), xb1Var, i));
        }
        if (i == 0) {
            x = xb1Var.x(w60Var.P);
            x2 = xb1Var.x(w60Var.R);
            xb1Var.D();
        } else {
            x = xb1Var.x(w60Var.Q);
            x2 = xb1Var.x(w60Var.S);
            xb1Var.D();
        }
        return x2 - x;
    }

    public boolean a(v60 v60Var) {
        if (this.a.contains(v60Var)) {
            return false;
        }
        this.a.add(v60Var);
        return true;
    }

    public void b(ArrayList arrayList) {
        int size = this.a.size();
        if (this.f != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                yd3 yd3Var = (yd3) arrayList.get(i);
                if (this.f == yd3Var.b) {
                    g(this.d, yd3Var);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public int c() {
        return this.b;
    }

    public int d() {
        return this.d;
    }

    public int f(xb1 xb1Var, int i) {
        if (this.a.size() == 0) {
            return 0;
        }
        return j(xb1Var, this.a, i);
    }

    public void g(int i, yd3 yd3Var) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            v60 v60Var = (v60) obj;
            yd3Var.a(v60Var);
            if (i == 0) {
                v60Var.Q0 = yd3Var.c();
            } else {
                v60Var.R0 = yd3Var.c();
            }
        }
        this.f = yd3Var.b;
    }

    public void h(boolean z) {
        this.c = z;
    }

    public void i(int i) {
        this.d = i;
    }

    public String toString() {
        String str = e() + " [" + this.b + "] <";
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            str = str + " " + ((v60) obj).u();
        }
        return str + " >";
    }
}
