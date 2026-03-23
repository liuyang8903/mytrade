package defpackage;

import defpackage.h50;
import defpackage.o50;
import java.util.ArrayList;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class rc {
    private final ArrayList a = new ArrayList();
    private a b = new a();
    private p50 c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class a {
        public o50.b a;
        public o50.b b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public boolean h;
        public boolean i;
        public boolean j;
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface b {
        void a();

        void b(o50 o50Var, a aVar);
    }

    public rc(p50 p50Var) {
        this.c = p50Var;
    }

    private boolean a(b bVar, o50 o50Var, boolean z) {
        this.b.a = o50Var.z();
        this.b.b = o50Var.N();
        this.b.c = o50Var.Q();
        this.b.d = o50Var.w();
        a aVar = this.b;
        aVar.i = false;
        aVar.j = z;
        o50.b bVar2 = aVar.a;
        o50.b bVar3 = o50.b.MATCH_CONSTRAINT;
        boolean z2 = bVar2 == bVar3;
        boolean z3 = aVar.b == bVar3;
        boolean z4 = z2 && o50Var.S > 0.0f;
        boolean z5 = z3 && o50Var.S > 0.0f;
        if (z4 && o50Var.n[0] == 4) {
            aVar.a = o50.b.FIXED;
        }
        if (z5 && o50Var.n[1] == 4) {
            aVar.b = o50.b.FIXED;
        }
        bVar.b(o50Var, aVar);
        o50Var.F0(this.b.e);
        o50Var.i0(this.b.f);
        o50Var.h0(this.b.h);
        o50Var.c0(this.b.g);
        a aVar2 = this.b;
        aVar2.j = false;
        return aVar2.i;
    }

    private void b(p50 p50Var) {
        int size = p50Var.G0.size();
        b W0 = p50Var.W0();
        for (int i = 0; i < size; i++) {
            o50 o50Var = (o50) p50Var.G0.get(i);
            if (!(o50Var instanceof mu0) && (!o50Var.e.e.j || !o50Var.f.e.j)) {
                o50.b t = o50Var.t(0);
                o50.b t2 = o50Var.t(1);
                o50.b bVar = o50.b.MATCH_CONSTRAINT;
                if (t != bVar || o50Var.l == 1 || t2 != bVar || o50Var.m == 1) {
                    a(W0, o50Var, false);
                }
            }
        }
        W0.a();
    }

    private void c(p50 p50Var, String str, int i, int i2) {
        int F = p50Var.F();
        int E = p50Var.E();
        p50Var.v0(0);
        p50Var.u0(0);
        p50Var.F0(i);
        p50Var.i0(i2);
        p50Var.v0(F);
        p50Var.u0(E);
        this.c.M0();
    }

    public long d(p50 p50Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        boolean z;
        int i10;
        long j;
        boolean z2;
        boolean z3;
        int i11;
        b bVar;
        boolean z4;
        boolean z5;
        boolean z6;
        int i12;
        b W0 = p50Var.W0();
        int size = p50Var.G0.size();
        int Q = p50Var.Q();
        int w = p50Var.w();
        boolean b2 = wr1.b(i, ChatMessage.IS_IMAGE);
        boolean z7 = b2 || wr1.b(i, 64);
        if (z7) {
            for (int i13 = 0; i13 < size; i13++) {
                o50 o50Var = (o50) p50Var.G0.get(i13);
                o50.b z8 = o50Var.z();
                o50.b bVar2 = o50.b.MATCH_CONSTRAINT;
                boolean z9 = (z8 == bVar2) && (o50Var.N() == bVar2) && o50Var.u() > 0.0f;
                if ((o50Var.W() && z9) || ((o50Var.Y() && z9) || (o50Var instanceof nz2) || o50Var.W() || o50Var.Y())) {
                    z7 = false;
                    break;
                }
            }
        }
        if (z7) {
            boolean z10 = y61.r;
        }
        if (z7 && ((i4 == 1073741824 && i6 == 1073741824) || b2)) {
            int min = Math.min(p50Var.D(), i5);
            int min2 = Math.min(p50Var.C(), i7);
            if (i4 == 1073741824 && p50Var.Q() != min) {
                p50Var.F0(min);
                p50Var.Z0();
            }
            if (i6 == 1073741824 && p50Var.w() != min2) {
                p50Var.i0(min2);
                p50Var.Z0();
            }
            if (i4 == 1073741824 && i6 == 1073741824) {
                z = p50Var.T0(b2);
                i10 = 2;
            } else {
                boolean U0 = p50Var.U0(b2);
                if (i4 == 1073741824) {
                    z6 = U0 & p50Var.V0(b2, 0);
                    i12 = 1;
                } else {
                    z6 = U0;
                    i12 = 0;
                }
                if (i6 == 1073741824) {
                    boolean V0 = p50Var.V0(b2, 1) & z6;
                    i10 = i12 + 1;
                    z = V0;
                } else {
                    i10 = i12;
                    z = z6;
                }
            }
            if (z) {
                p50Var.J0(i4 == 1073741824, i6 == 1073741824);
            }
        } else {
            z = false;
            i10 = 0;
        }
        long j2 = 0;
        if (z && i10 == 2) {
            return 0L;
        }
        if (size > 0) {
            b(p50Var);
        }
        int X0 = p50Var.X0();
        int size2 = this.a.size();
        if (size > 0) {
            c(p50Var, "First pass", Q, w);
        }
        if (size2 > 0) {
            o50.b z11 = p50Var.z();
            o50.b bVar3 = o50.b.WRAP_CONTENT;
            boolean z12 = z11 == bVar3;
            boolean z13 = p50Var.N() == bVar3;
            int max = Math.max(p50Var.Q(), this.c.F());
            int max2 = Math.max(p50Var.w(), this.c.E());
            int i14 = 0;
            boolean z14 = false;
            while (i14 < size2) {
                long j3 = j2;
                o50 o50Var2 = (o50) this.a.get(i14);
                if (o50Var2 instanceof nz2) {
                    int Q2 = o50Var2.Q();
                    int w2 = o50Var2.w();
                    boolean a2 = z14 | a(W0, o50Var2, true);
                    z4 = z13;
                    int Q3 = o50Var2.Q();
                    int w3 = o50Var2.w();
                    if (Q3 != Q2) {
                        o50Var2.F0(Q3);
                        if (z12 && o50Var2.J() > max) {
                            max = Math.max(max, o50Var2.J() + o50Var2.n(h50.b.RIGHT).c());
                        }
                        z5 = true;
                    } else {
                        z5 = a2;
                    }
                    if (w3 != w2) {
                        o50Var2.i0(w3);
                        if (z4 && o50Var2.q() > max2) {
                            max2 = Math.max(max2, o50Var2.q() + o50Var2.n(h50.b.BOTTOM).c());
                        }
                        z5 = true;
                    }
                    z14 = z5 | ((nz2) o50Var2).W0();
                } else {
                    z4 = z13;
                }
                i14++;
                j2 = j3;
                z13 = z4;
            }
            j = j2;
            boolean z15 = z13;
            int i15 = 0;
            while (i15 < 2) {
                int i16 = 0;
                while (i16 < size2) {
                    o50 o50Var3 = (o50) this.a.get(i16);
                    if (((o50Var3 instanceof jv0) && !(o50Var3 instanceof nz2)) || (o50Var3 instanceof mu0) || o50Var3.P() == 8 || ((o50Var3.e.e.j && o50Var3.f.e.j) || (o50Var3 instanceof nz2))) {
                        i11 = i15;
                        bVar = W0;
                    } else {
                        int Q4 = o50Var3.Q();
                        int w4 = o50Var3.w();
                        int o = o50Var3.o();
                        i11 = i15;
                        z14 |= a(W0, o50Var3, true);
                        int Q5 = o50Var3.Q();
                        bVar = W0;
                        int w5 = o50Var3.w();
                        if (Q5 != Q4) {
                            o50Var3.F0(Q5);
                            if (z12 && o50Var3.J() > max) {
                                max = Math.max(max, o50Var3.J() + o50Var3.n(h50.b.RIGHT).c());
                            }
                            z14 = true;
                        }
                        if (w5 != w4) {
                            o50Var3.i0(w5);
                            if (z15 && o50Var3.q() > max2) {
                                max2 = Math.max(max2, o50Var3.q() + o50Var3.n(h50.b.BOTTOM).c());
                            }
                            z14 = true;
                        }
                        if (o50Var3.T() && o != o50Var3.o()) {
                            z14 = true;
                        }
                    }
                    i16++;
                    W0 = bVar;
                    i15 = i11;
                }
                int i17 = i15;
                b bVar4 = W0;
                if (z14) {
                    c(p50Var, "intermediate pass", Q, w);
                    z14 = false;
                }
                i15 = i17 + 1;
                W0 = bVar4;
            }
            if (z14) {
                c(p50Var, "2nd pass", Q, w);
                if (p50Var.Q() < max) {
                    p50Var.F0(max);
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (p50Var.w() < max2) {
                    p50Var.i0(max2);
                    z3 = true;
                } else {
                    z3 = z2;
                }
                if (z3) {
                    c(p50Var, "3rd pass", Q, w);
                }
            }
        } else {
            j = 0;
        }
        p50Var.i1(X0);
        return j;
    }

    public void e(p50 p50Var) {
        int i;
        this.a.clear();
        int size = p50Var.G0.size();
        while (i < size) {
            o50 o50Var = (o50) p50Var.G0.get(i);
            o50.b z = o50Var.z();
            o50.b bVar = o50.b.MATCH_CONSTRAINT;
            if (z != bVar) {
                o50.b z2 = o50Var.z();
                o50.b bVar2 = o50.b.MATCH_PARENT;
                i = (z2 == bVar2 || o50Var.N() == bVar || o50Var.N() == bVar2) ? 0 : i + 1;
            }
            this.a.add(o50Var);
        }
        p50Var.Z0();
    }
}
