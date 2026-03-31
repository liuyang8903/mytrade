package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class c74 extends j54 {
    private final e74 m;
    protected e74 n;
    protected boolean o = false;

    protected c74(e74 e74Var) {
        this.m = e74Var;
        this.n = (e74) e74Var.y(4, null, null);
    }

    private static final void n(e74 e74Var, e74 e74Var2) {
        x84.a().b(e74Var.getClass()).f(e74Var, e74Var2);
    }

    @Override // defpackage.q84
    public final /* synthetic */ p84 a() {
        return this.m;
    }

    @Override // defpackage.j54
    protected final /* synthetic */ j54 i(k54 k54Var) {
        p((e74) k54Var);
        return this;
    }

    @Override // defpackage.j54
    public final /* bridge */ /* synthetic */ j54 k(byte[] bArr, int i, int i2) {
        q(bArr, 0, i2, q64.c);
        return this;
    }

    @Override // defpackage.j54
    public final /* bridge */ /* synthetic */ j54 m(byte[] bArr, int i, int i2, q64 q64Var) {
        q(bArr, 0, i2, q64Var);
        return this;
    }

    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public final c74 clone() {
        c74 c74Var = (c74) this.m.y(5, null, null);
        c74Var.p(l());
        return c74Var;
    }

    public final c74 p(e74 e74Var) {
        if (this.o) {
            t();
            this.o = false;
        }
        n(this.n, e74Var);
        return this;
    }

    public final c74 q(byte[] bArr, int i, int i2, q64 q64Var) {
        if (this.o) {
            t();
            this.o = false;
        }
        try {
            x84.a().b(this.n.getClass()).h(this.n, bArr, 0, i2, new n54(q64Var));
            return this;
        } catch (IndexOutOfBoundsException unused) {
            throw n74.f();
        } catch (n74 e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002e, code lost:
    
        if (r3 != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.e74 r() {
        /*
            r5 = this;
            e74 r0 = r5.l()
            r1 = 1
            r2 = 0
            java.lang.Object r3 = r0.y(r1, r2, r2)
            java.lang.Byte r3 = (java.lang.Byte) r3
            byte r3 = r3.byteValue()
            if (r3 != r1) goto L13
            goto L30
        L13:
            if (r3 == 0) goto L31
            x84 r3 = defpackage.x84.a()
            java.lang.Class r4 = r0.getClass()
            a94 r3 = r3.b(r4)
            boolean r3 = r3.c(r0)
            if (r1 == r3) goto L29
            r1 = r2
            goto L2a
        L29:
            r1 = r0
        L2a:
            r4 = 2
            r0.y(r4, r1, r2)
            if (r3 == 0) goto L31
        L30:
            return r0
        L31:
            i94 r1 = new i94
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c74.r():e74");
    }

    @Override // defpackage.o84
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public e74 l() {
        if (this.o) {
            return this.n;
        }
        e74 e74Var = this.n;
        x84.a().b(e74Var.getClass()).a(e74Var);
        this.o = true;
        return this.n;
    }

    protected void t() {
        e74 e74Var = (e74) this.n.y(4, null, null);
        n(e74Var, this.n);
        this.n = e74Var;
    }
}
