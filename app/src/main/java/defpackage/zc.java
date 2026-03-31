package defpackage;

import defpackage.o60;
import defpackage.v60;
import java.util.ArrayList;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class zc {
    private final ArrayList a = new ArrayList();
    private a b = new a();
    private w60 c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class a {
        public static int k = 0;
        public static int l = 1;
        public static int m = 2;
        public v60.b a;
        public v60.b b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public boolean h;
        public boolean i;
        public int j;
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface b {
        void a();

        void b(v60 v60Var, a aVar);
    }

    public zc(w60 w60Var) {
        this.c = w60Var;
    }

    private boolean a(b bVar, v60 v60Var, int i) {
        this.b.a = v60Var.B();
        this.b.b = v60Var.R();
        this.b.c = v60Var.U();
        this.b.d = v60Var.y();
        a aVar = this.b;
        aVar.i = false;
        aVar.j = i;
        v60.b bVar2 = aVar.a;
        v60.b bVar3 = v60.b.MATCH_CONSTRAINT;
        boolean z = bVar2 == bVar3;
        boolean z2 = aVar.b == bVar3;
        boolean z3 = z && v60Var.e0 > 0.0f;
        boolean z4 = z2 && v60Var.e0 > 0.0f;
        if (z3 && v60Var.x[0] == 4) {
            aVar.a = v60.b.FIXED;
        }
        if (z4 && v60Var.x[1] == 4) {
            aVar.b = v60.b.FIXED;
        }
        bVar.b(v60Var, aVar);
        v60Var.f1(this.b.e);
        v60Var.G0(this.b.f);
        v60Var.F0(this.b.h);
        v60Var.v0(this.b.g);
        a aVar2 = this.b;
        aVar2.j = a.k;
        return aVar2.i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x008d, code lost:
    
        if (r8 != r9) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0094, code lost:
    
        if (r5.e0 <= 0.0f) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void b(defpackage.w60 r13) {
        /*
            r12 = this;
            java.util.ArrayList r0 = r13.T0
            int r0 = r0.size()
            r1 = 64
            boolean r1 = r13.O1(r1)
            zc$b r2 = r13.D1()
            r3 = 0
            r4 = r3
        L12:
            if (r4 >= r0) goto La4
            java.util.ArrayList r5 = r13.T0
            java.lang.Object r5 = r5.get(r4)
            v60 r5 = (defpackage.v60) r5
            boolean r6 = r5 instanceof defpackage.ry0
            if (r6 == 0) goto L22
            goto La0
        L22:
            boolean r6 = r5 instanceof defpackage.xb
            if (r6 == 0) goto L28
            goto La0
        L28:
            boolean r6 = r5.j0()
            if (r6 == 0) goto L30
            goto La0
        L30:
            if (r1 == 0) goto L47
            c11 r6 = r5.e
            if (r6 == 0) goto L47
            xa3 r7 = r5.f
            if (r7 == 0) goto L47
            rf0 r6 = r6.e
            boolean r6 = r6.j
            if (r6 == 0) goto L47
            rf0 r6 = r7.e
            boolean r6 = r6.j
            if (r6 == 0) goto L47
            goto La0
        L47:
            v60$b r6 = r5.v(r3)
            r7 = 1
            v60$b r8 = r5.v(r7)
            v60$b r9 = v60.b.MATCH_CONSTRAINT
            if (r6 != r9) goto L60
            int r10 = r5.v
            if (r10 == r7) goto L60
            if (r8 != r9) goto L60
            int r10 = r5.w
            if (r10 == r7) goto L60
            r10 = r7
            goto L61
        L60:
            r10 = r3
        L61:
            if (r10 != 0) goto L97
            boolean r11 = r13.O1(r7)
            if (r11 == 0) goto L97
            boolean r11 = r5 instanceof defpackage.id3
            if (r11 != 0) goto L97
            if (r6 != r9) goto L7c
            int r11 = r5.v
            if (r11 != 0) goto L7c
            if (r8 == r9) goto L7c
            boolean r11 = r5.g0()
            if (r11 != 0) goto L7c
            r10 = r7
        L7c:
            if (r8 != r9) goto L8b
            int r11 = r5.w
            if (r11 != 0) goto L8b
            if (r6 == r9) goto L8b
            boolean r11 = r5.g0()
            if (r11 != 0) goto L8b
            r10 = r7
        L8b:
            if (r6 == r9) goto L8f
            if (r8 != r9) goto L97
        L8f:
            float r6 = r5.e0
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L97
            goto L98
        L97:
            r7 = r10
        L98:
            if (r7 == 0) goto L9b
            goto La0
        L9b:
            int r6 = zc.a.k
            r12.a(r2, r5, r6)
        La0:
            int r4 = r4 + 1
            goto L12
        La4:
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zc.b(w60):void");
    }

    private void c(w60 w60Var, String str, int i, int i2, int i3) {
        int J = w60Var.J();
        int I = w60Var.I();
        w60Var.V0(0);
        w60Var.U0(0);
        w60Var.f1(i2);
        w60Var.G0(i3);
        w60Var.V0(J);
        w60Var.U0(I);
        this.c.S1(i);
        this.c.n1();
    }

    public long d(w60 w60Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        boolean z;
        int i10;
        int i11;
        int i12;
        w60 w60Var2;
        long j;
        int i13;
        int i14;
        boolean z2;
        zc zcVar = this;
        b D1 = w60Var.D1();
        int size = w60Var.T0.size();
        int U = w60Var.U();
        int y = w60Var.y();
        boolean b2 = wz1.b(i, ChatMessage.IS_IMAGE);
        boolean z3 = b2 || wz1.b(i, 64);
        if (z3) {
            for (int i15 = 0; i15 < size; i15++) {
                v60 v60Var = (v60) w60Var.T0.get(i15);
                v60.b B = v60Var.B();
                v60.b bVar = v60.b.MATCH_CONSTRAINT;
                boolean z4 = (B == bVar) && (v60Var.R() == bVar) && v60Var.w() > 0.0f;
                if ((v60Var.g0() && z4) || ((v60Var.i0() && z4) || (v60Var instanceof id3) || v60Var.g0() || v60Var.i0())) {
                    z3 = false;
                    break;
                }
            }
        }
        if (z3) {
            boolean z5 = xb1.r;
        }
        boolean z6 = z3 & ((i4 == 1073741824 && i6 == 1073741824) || b2);
        int i16 = 2;
        if (z6) {
            int min = Math.min(w60Var.H(), i5);
            int min2 = Math.min(w60Var.G(), i7);
            if (i4 == 1073741824 && w60Var.U() != min) {
                w60Var.f1(min);
                w60Var.H1();
            }
            if (i6 == 1073741824 && w60Var.y() != min2) {
                w60Var.G0(min2);
                w60Var.H1();
            }
            if (i4 == 1073741824 && i6 == 1073741824) {
                z = w60Var.A1(b2);
                i10 = 2;
            } else {
                boolean B1 = w60Var.B1(b2);
                if (i4 == 1073741824) {
                    B1 &= w60Var.C1(b2, 0);
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                if (i6 == 1073741824) {
                    z = w60Var.C1(b2, 1) & B1;
                    i10++;
                } else {
                    z = B1;
                }
            }
            if (z) {
                w60Var.k1(i4 == 1073741824, i6 == 1073741824);
            }
        } else {
            z = false;
            i10 = 0;
        }
        long j2 = 0;
        if (z && i10 == 2) {
            return 0L;
        }
        int E1 = w60Var.E1();
        if (size > 0) {
            b(w60Var);
        }
        e(w60Var);
        int size2 = zcVar.a.size();
        if (size > 0) {
            zcVar.c(w60Var, "First pass", 0, U, y);
            i11 = U;
            i12 = y;
        } else {
            i11 = U;
            i12 = y;
        }
        if (size2 > 0) {
            v60.b B2 = w60Var.B();
            v60.b bVar2 = v60.b.WRAP_CONTENT;
            boolean z7 = B2 == bVar2;
            boolean z8 = w60Var.R() == bVar2;
            int max = Math.max(w60Var.U(), zcVar.c.J());
            int max2 = Math.max(w60Var.y(), zcVar.c.I());
            int i17 = 0;
            boolean z9 = false;
            while (i17 < size2) {
                long j3 = j2;
                v60 v60Var2 = (v60) zcVar.a.get(i17);
                if (v60Var2 instanceof id3) {
                    int U2 = v60Var2.U();
                    int y2 = v60Var2.y();
                    boolean a2 = z9 | zcVar.a(D1, v60Var2, a.l);
                    i14 = i11;
                    int U3 = v60Var2.U();
                    z2 = z6;
                    int y3 = v60Var2.y();
                    if (U3 != U2) {
                        v60Var2.f1(U3);
                        if (z7 && v60Var2.N() > max) {
                            max = Math.max(max, v60Var2.N() + v60Var2.p(o60.b.RIGHT).f());
                        }
                        a2 = true;
                    }
                    if (y3 != y2) {
                        v60Var2.G0(y3);
                        if (z8 && v60Var2.s() > max2) {
                            max2 = Math.max(max2, v60Var2.s() + v60Var2.p(o60.b.BOTTOM).f());
                        }
                        a2 = true;
                    }
                    z9 = a2 | ((id3) v60Var2).A1();
                } else {
                    i14 = i11;
                    z2 = z6;
                }
                i17++;
                i11 = i14;
                j2 = j3;
                z6 = z2;
                i16 = 2;
            }
            int i18 = i11;
            boolean z10 = z6;
            j = j2;
            int i19 = i16;
            int i20 = 0;
            while (i20 < i19) {
                int i21 = 0;
                while (i21 < size2) {
                    v60 v60Var3 = (v60) zcVar.a.get(i21);
                    if (((v60Var3 instanceof wz0) && !(v60Var3 instanceof id3)) || (v60Var3 instanceof ry0) || v60Var3.T() == 8 || ((z10 && v60Var3.e.e.j && v60Var3.f.e.j) || (v60Var3 instanceof id3))) {
                        i13 = i20;
                    } else {
                        int U4 = v60Var3.U();
                        int y4 = v60Var3.y();
                        int q = v60Var3.q();
                        int i22 = a.l;
                        if (i20 == 1) {
                            i22 = a.m;
                        }
                        boolean a3 = z9 | zcVar.a(D1, v60Var3, i22);
                        int U5 = v60Var3.U();
                        i13 = i20;
                        int y5 = v60Var3.y();
                        if (U5 != U4) {
                            v60Var3.f1(U5);
                            if (z7 && v60Var3.N() > max) {
                                max = Math.max(max, v60Var3.N() + v60Var3.p(o60.b.RIGHT).f());
                            }
                            a3 = true;
                        }
                        if (y5 != y4) {
                            v60Var3.G0(y5);
                            if (z8 && v60Var3.s() > max2) {
                                max2 = Math.max(max2, v60Var3.s() + v60Var3.p(o60.b.BOTTOM).f());
                            }
                            a3 = true;
                        }
                        z9 = (!v60Var3.X() || q == v60Var3.q()) ? a3 : true;
                    }
                    i21++;
                    zcVar = this;
                    i20 = i13;
                }
                int i23 = i20;
                if (!z9) {
                    break;
                }
                i20 = i23 + 1;
                c(w60Var, "intermediate pass", i20, i18, i12);
                i19 = 2;
                z9 = false;
                zcVar = this;
            }
            w60Var2 = w60Var;
        } else {
            w60Var2 = w60Var;
            j = 0;
        }
        w60Var2.R1(E1);
        return j;
    }

    public void e(w60 w60Var) {
        this.a.clear();
        int size = w60Var.T0.size();
        for (int i = 0; i < size; i++) {
            v60 v60Var = (v60) w60Var.T0.get(i);
            v60.b B = v60Var.B();
            v60.b bVar = v60.b.MATCH_CONSTRAINT;
            if (B == bVar || v60Var.R() == bVar) {
                this.a.add(v60Var);
            }
        }
        w60Var.H1();
    }
}
