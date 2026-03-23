package defpackage;

import defpackage.d8;
import java.util.Arrays;
import java.util.Comparator;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class bx1 extends d8 {
    private int g;
    private pg2[] h;
    private pg2[] i;
    private int j;
    b k;
    ai l;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(pg2 pg2Var, pg2 pg2Var2) {
            return pg2Var.c - pg2Var2.c;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements Comparable {
        pg2 m;
        bx1 n;

        public b(bx1 bx1Var) {
            this.n = bx1Var;
        }

        public boolean a(pg2 pg2Var, float f) {
            boolean z = true;
            if (!this.m.a) {
                for (int i = 0; i < 9; i++) {
                    float f2 = pg2Var.i[i];
                    if (f2 != 0.0f) {
                        float f3 = f2 * f;
                        if (Math.abs(f3) < 1.0E-4f) {
                            f3 = 0.0f;
                        }
                        this.m.i[i] = f3;
                    } else {
                        this.m.i[i] = 0.0f;
                    }
                }
                return true;
            }
            for (int i2 = 0; i2 < 9; i2++) {
                float[] fArr = this.m.i;
                float f4 = fArr[i2] + (pg2Var.i[i2] * f);
                fArr[i2] = f4;
                if (Math.abs(f4) < 1.0E-4f) {
                    this.m.i[i2] = 0.0f;
                } else {
                    z = false;
                }
            }
            if (z) {
                bx1.this.G(this.m);
            }
            return false;
        }

        public void b(pg2 pg2Var) {
            this.m = pg2Var;
        }

        public final boolean c() {
            for (int i = 8; i >= 0; i--) {
                float f = this.m.i[i];
                if (f > 0.0f) {
                    return false;
                }
                if (f < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.m.c - ((pg2) obj).c;
        }

        public final boolean d(pg2 pg2Var) {
            int i = 8;
            while (true) {
                if (i < 0) {
                    break;
                }
                float f = pg2Var.i[i];
                float f2 = this.m.i[i];
                if (f2 == f) {
                    i--;
                } else if (f2 < f) {
                    return true;
                }
            }
            return false;
        }

        public void e() {
            Arrays.fill(this.m.i, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.m != null) {
                for (int i = 0; i < 9; i++) {
                    str = str + this.m.i[i] + " ";
                }
            }
            return str + "] " + this.m;
        }
    }

    public bx1(ai aiVar) {
        super(aiVar);
        this.g = ChatMessage.IS_IMAGE;
        this.h = new pg2[ChatMessage.IS_IMAGE];
        this.i = new pg2[ChatMessage.IS_IMAGE];
        this.j = 0;
        this.k = new b(this);
        this.l = aiVar;
    }

    private final void F(pg2 pg2Var) {
        int i;
        int i2 = this.j + 1;
        pg2[] pg2VarArr = this.h;
        if (i2 > pg2VarArr.length) {
            pg2[] pg2VarArr2 = (pg2[]) Arrays.copyOf(pg2VarArr, pg2VarArr.length * 2);
            this.h = pg2VarArr2;
            this.i = (pg2[]) Arrays.copyOf(pg2VarArr2, pg2VarArr2.length * 2);
        }
        pg2[] pg2VarArr3 = this.h;
        int i3 = this.j;
        pg2VarArr3[i3] = pg2Var;
        int i4 = i3 + 1;
        this.j = i4;
        if (i4 > 1 && pg2VarArr3[i3].c > pg2Var.c) {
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
        pg2Var.a = true;
        pg2Var.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(pg2 pg2Var) {
        int i = 0;
        while (i < this.j) {
            if (this.h[i] == pg2Var) {
                while (true) {
                    int i2 = this.j;
                    if (i >= i2 - 1) {
                        this.j = i2 - 1;
                        pg2Var.a = false;
                        return;
                    } else {
                        pg2[] pg2VarArr = this.h;
                        int i3 = i + 1;
                        pg2VarArr[i] = pg2VarArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.d8
    public void C(d8 d8Var, boolean z) {
        pg2 pg2Var = d8Var.a;
        if (pg2Var == null) {
            return;
        }
        d8.a aVar = d8Var.e;
        int c = aVar.c();
        for (int i = 0; i < c; i++) {
            pg2 d = aVar.d(i);
            float g = aVar.g(i);
            this.k.b(d);
            if (this.k.a(pg2Var, g)) {
                F(d);
            }
            this.b += d8Var.b * g;
        }
        G(pg2Var);
    }

    @Override // defpackage.d8, y61.a
    public pg2 a(y61 y61Var, boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.j; i2++) {
            pg2 pg2Var = this.h[i2];
            if (!zArr[pg2Var.c]) {
                this.k.b(pg2Var);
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

    @Override // defpackage.d8, y61.a
    public void c(pg2 pg2Var) {
        this.k.b(pg2Var);
        this.k.e();
        pg2Var.i[pg2Var.e] = 1.0f;
        F(pg2Var);
    }

    @Override // defpackage.d8, y61.a
    public void clear() {
        this.j = 0;
        this.b = 0.0f;
    }

    @Override // defpackage.d8
    public String toString() {
        String str = " goal -> (" + this.b + ") : ";
        for (int i = 0; i < this.j; i++) {
            this.k.b(this.h[i]);
            str = str + this.k + " ";
        }
        return str;
    }
}
