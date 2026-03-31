package defpackage;

import defpackage.a8;
import java.util.Arrays;
import java.util.Comparator;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class f62 extends a8 {
    private int g;
    private xr2[] h;
    private xr2[] i;
    private int j;
    b k;
    qi l;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(xr2 xr2Var, xr2 xr2Var2) {
            return xr2Var.o - xr2Var2.o;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b {
        xr2 a;
        f62 b;

        public b(f62 f62Var) {
            this.b = f62Var;
        }

        public boolean a(xr2 xr2Var, float f) {
            boolean z = true;
            if (!this.a.m) {
                for (int i = 0; i < 9; i++) {
                    float f2 = xr2Var.u[i];
                    if (f2 != 0.0f) {
                        float f3 = f2 * f;
                        if (Math.abs(f3) < 1.0E-4f) {
                            f3 = 0.0f;
                        }
                        this.a.u[i] = f3;
                    } else {
                        this.a.u[i] = 0.0f;
                    }
                }
                return true;
            }
            for (int i2 = 0; i2 < 9; i2++) {
                float[] fArr = this.a.u;
                float f4 = fArr[i2] + (xr2Var.u[i2] * f);
                fArr[i2] = f4;
                if (Math.abs(f4) < 1.0E-4f) {
                    this.a.u[i2] = 0.0f;
                } else {
                    z = false;
                }
            }
            if (z) {
                f62.this.G(this.a);
            }
            return false;
        }

        public void b(xr2 xr2Var) {
            this.a = xr2Var;
        }

        public final boolean c() {
            for (int i = 8; i >= 0; i--) {
                float f = this.a.u[i];
                if (f > 0.0f) {
                    return false;
                }
                if (f < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean d(xr2 xr2Var) {
            int i = 8;
            while (true) {
                if (i < 0) {
                    break;
                }
                float f = xr2Var.u[i];
                float f2 = this.a.u[i];
                if (f2 == f) {
                    i--;
                } else if (f2 < f) {
                    return true;
                }
            }
            return false;
        }

        public void e() {
            Arrays.fill(this.a.u, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.a != null) {
                for (int i = 0; i < 9; i++) {
                    str = str + this.a.u[i] + " ";
                }
            }
            return str + "] " + this.a;
        }
    }

    public f62(qi qiVar) {
        super(qiVar);
        this.g = ChatMessage.IS_IMAGE;
        this.h = new xr2[ChatMessage.IS_IMAGE];
        this.i = new xr2[ChatMessage.IS_IMAGE];
        this.j = 0;
        this.k = new b(this);
        this.l = qiVar;
    }

    private final void F(xr2 xr2Var) {
        int i;
        int i2 = this.j + 1;
        xr2[] xr2VarArr = this.h;
        if (i2 > xr2VarArr.length) {
            xr2[] xr2VarArr2 = (xr2[]) Arrays.copyOf(xr2VarArr, xr2VarArr.length * 2);
            this.h = xr2VarArr2;
            this.i = (xr2[]) Arrays.copyOf(xr2VarArr2, xr2VarArr2.length * 2);
        }
        xr2[] xr2VarArr3 = this.h;
        int i3 = this.j;
        xr2VarArr3[i3] = xr2Var;
        int i4 = i3 + 1;
        this.j = i4;
        if (i4 > 1 && xr2VarArr3[i3].o > xr2Var.o) {
            int i5 = 0;
            while (true) {
                i = this.j;
                if (i5 >= i) {
                    break;
                }
                this.i[i5] = this.h[i5];
                i5++;
            }
            Arrays.sort(this.i, 0, i, new a());
            for (int i6 = 0; i6 < this.j; i6++) {
                this.h[i6] = this.i[i6];
            }
        }
        xr2Var.m = true;
        xr2Var.d(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(xr2 xr2Var) {
        int i = 0;
        while (i < this.j) {
            if (this.h[i] == xr2Var) {
                while (true) {
                    int i2 = this.j;
                    if (i >= i2 - 1) {
                        this.j = i2 - 1;
                        xr2Var.m = false;
                        return;
                    } else {
                        xr2[] xr2VarArr = this.h;
                        int i3 = i + 1;
                        xr2VarArr[i] = xr2VarArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.a8
    public void B(xb1 xb1Var, a8 a8Var, boolean z) {
        xr2 xr2Var = a8Var.a;
        if (xr2Var == null) {
            return;
        }
        a8.a aVar = a8Var.e;
        int c = aVar.c();
        for (int i = 0; i < c; i++) {
            xr2 d = aVar.d(i);
            float g = aVar.g(i);
            this.k.b(d);
            if (this.k.a(xr2Var, g)) {
                F(d);
            }
            this.b += a8Var.b * g;
        }
        G(xr2Var);
    }

    @Override // defpackage.a8, xb1.a
    public xr2 a(xb1 xb1Var, boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.j; i2++) {
            xr2 xr2Var = this.h[i2];
            if (!zArr[xr2Var.o]) {
                this.k.b(xr2Var);
                if (i == -1) {
                    if (!this.k.c()) {
                    }
                    i = i2;
                } else {
                    if (!this.k.d(this.h[i])) {
                    }
                    i = i2;
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.h[i];
    }

    @Override // defpackage.a8, xb1.a
    public void c(xr2 xr2Var) {
        this.k.b(xr2Var);
        this.k.e();
        xr2Var.u[xr2Var.q] = 1.0f;
        F(xr2Var);
    }

    @Override // defpackage.a8, xb1.a
    public void clear() {
        this.j = 0;
        this.b = 0.0f;
    }

    @Override // defpackage.a8, xb1.a
    public boolean isEmpty() {
        return this.j == 0;
    }

    @Override // defpackage.a8
    public String toString() {
        String str = " goal -> (" + this.b + ") : ";
        for (int i = 0; i < this.j; i++) {
            this.k.b(this.h[i]);
            str = str + this.k + " ";
        }
        return str;
    }
}
