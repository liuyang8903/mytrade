package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class yx1 {
    private final mo1 a;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends u80 {
        /* synthetic */ Object m;
        int o;

        a(s80 s80Var) {
            super(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            this.m = obj;
            this.o |= Integer.MIN_VALUE;
            return yx1.this.a(null, this);
        }
    }

    public yx1(int i) {
        this.a = nt2.a(new int[i]);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(defpackage.or0 r5, defpackage.s80 r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof yx1.a
            if (r0 == 0) goto L13
            r0 = r6
            yx1$a r0 = (yx1.a) r0
            int r1 = r0.o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.o = r1
            goto L18
        L13:
            yx1$a r0 = new yx1$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.m
            java.lang.Object r1 = defpackage.l61.e()
            int r2 = r0.o
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2d:
            defpackage.bf2.b(r6)
            goto L3f
        L31:
            defpackage.bf2.b(r6)
            mo1 r6 = r4.a
            r0.o = r3
            java.lang.Object r5 = r6.b(r5, r0)
            if (r5 != r1) goto L3f
            return r1
        L3f:
            r91 r5 = new r91
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx1.a(or0, s80):java.lang.Object");
    }

    public final void b(Set set) {
        Object value;
        int[] iArr;
        k61.e(set, "tableIds");
        if (set.isEmpty()) {
            return;
        }
        mo1 mo1Var = this.a;
        do {
            value = mo1Var.getValue();
            int[] iArr2 = (int[]) value;
            int length = iArr2.length;
            iArr = new int[length];
            for (int i = 0; i < length; i++) {
                iArr[i] = set.contains(Integer.valueOf(i)) ? iArr2[i] + 1 : iArr2[i];
            }
        } while (!mo1Var.c(value, iArr));
    }
}
