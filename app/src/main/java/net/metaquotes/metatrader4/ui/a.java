package net.metaquotes.metatrader4.ui;

import android.content.Intent;
import android.os.Bundle;
import defpackage.bo0;
import defpackage.g52;
import defpackage.ii1;
import defpackage.l80;
import defpackage.mk2;
import defpackage.n70;
import defpackage.of1;
import defpackage.oh;
import defpackage.or1;
import defpackage.p70;
import defpackage.qu2;
import defpackage.re2;
import defpackage.t21;
import defpackage.te2;
import defpackage.tv2;
import defpackage.tx2;
import defpackage.v11;
import defpackage.w11;
import defpackage.yx2;
import defpackage.zr0;
import net.metaquotes.channels.e1;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class a extends tx2 {
    private final or1 n;
    private final tv2 o;
    private final e1 p;
    private final ii1 q;
    private final re2 r;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: net.metaquotes.metatrader4.ui.a$a, reason: collision with other inner class name */
    public interface InterfaceC0144a {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: net.metaquotes.metatrader4.ui.a$a$a, reason: collision with other inner class name */
        public static final class C0145a implements InterfaceC0144a {
            private final int a;
            private final int b;
            private final Bundle c;

            public C0145a(int i, int i2, Bundle bundle) {
                this.a = i;
                this.b = i2;
                this.c = bundle;
            }

            public final Bundle a() {
                return this.c;
            }

            public final int b() {
                return this.b;
            }

            public final int c() {
                return this.a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0145a)) {
                    return false;
                }
                C0145a c0145a = (C0145a) obj;
                return this.a == c0145a.a && this.b == c0145a.b && v11.a(this.c, c0145a.c);
            }

            public int hashCode() {
                int i = ((this.a * 31) + this.b) * 31;
                Bundle bundle = this.c;
                return i + (bundle == null ? 0 : bundle.hashCode());
            }

            public String toString() {
                return "NavigateTo(host=" + this.a + ", destination=" + this.b + ", args=" + this.c + ")";
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends mk2 implements zr0 {
        int q;
        final /* synthetic */ Intent r;
        final /* synthetic */ a s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Intent intent, a aVar, n70 n70Var) {
            super(2, n70Var);
            this.r = intent;
            this.s = aVar;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((b) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return new b(this.r, this.s, n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                Intent intent = this.r;
                if (intent == null) {
                    return qu2.a;
                }
                a aVar = this.s;
                this.q = 1;
                if (aVar.q(intent, this) == c) {
                    return c;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
            }
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class c extends p70 {
        Object p;
        Object q;
        /* synthetic */ Object r;
        int t;

        c(n70 n70Var) {
            super(n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            this.r = obj;
            this.t |= Integer.MIN_VALUE;
            return a.this.q(null, this);
        }
    }

    public a(or1 or1Var, tv2 tv2Var, e1 e1Var) {
        v11.e(or1Var, "openNotification");
        v11.e(tv2Var, "_mDeepLinks");
        v11.e(e1Var, "globalSearch");
        this.n = or1Var;
        this.o = tv2Var;
        this.p = e1Var;
        ii1 b2 = te2.b(0, 0, null, 7, null);
        this.q = b2;
        this.r = bo0.a(b2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0095, code lost:
    
        if (r2.b(r4, r0) == r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0097, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0074, code lost:
    
        if (s(r2, r0) == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object q(android.content.Intent r7, defpackage.n70 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof net.metaquotes.metatrader4.ui.a.c
            if (r0 == 0) goto L13
            r0 = r8
            net.metaquotes.metatrader4.ui.a$c r0 = (net.metaquotes.metatrader4.ui.a.c) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            net.metaquotes.metatrader4.ui.a$c r0 = new net.metaquotes.metatrader4.ui.a$c
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.r
            java.lang.Object r1 = defpackage.w11.c()
            int r2 = r0.t
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4a
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r7 = r0.q
            nr1 r7 = (defpackage.nr1) r7
            java.lang.Object r7 = r0.p
            android.content.Intent r7 = (android.content.Intent) r7
            defpackage.g52.b(r8)
            goto L98
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            java.lang.Object r7 = r0.q
            nr1 r7 = (defpackage.nr1) r7
            java.lang.Object r2 = r0.p
            android.content.Intent r2 = (android.content.Intent) r2
            defpackage.g52.b(r8)
            r8 = r7
            r7 = r2
            goto L77
        L4a:
            defpackage.g52.b(r8)
            or1 r8 = r6.n
            nr1 r8 = r8.a(r7)
            boolean r2 = r8 instanceof nr1.b
            if (r2 == 0) goto L5b
            r6.r(r7)
            goto L77
        L5b:
            boolean r2 = r8 instanceof nr1.a
            if (r2 == 0) goto L9e
            r2 = r8
            nr1$a r2 = (nr1.a) r2
            android.os.Bundle r2 = r2.a()
            r0.p = r7
            java.lang.Object r5 = defpackage.zg2.a(r8)
            r0.q = r5
            r0.t = r4
            java.lang.Object r2 = r6.s(r2, r0)
            if (r2 != r1) goto L77
            goto L97
        L77:
            net.metaquotes.metatrader4.terminal.a r2 = net.metaquotes.metatrader4.terminal.a.r0()
            if (r2 == 0) goto L9b
            tv2 r2 = r6.o
            android.net.Uri r4 = r7.getData()
            java.lang.Object r7 = defpackage.zg2.a(r7)
            r0.p = r7
            java.lang.Object r7 = defpackage.zg2.a(r8)
            r0.q = r7
            r0.t = r3
            java.lang.Object r7 = r2.b(r4, r0)
            if (r7 != r1) goto L98
        L97:
            return r1
        L98:
            qu2 r7 = defpackage.qu2.a
            return r7
        L9b:
            qu2 r7 = defpackage.qu2.a
            return r7
        L9e:
            bo1 r7 = new bo1
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.metatrader4.ui.a.q(android.content.Intent, n70):java.lang.Object");
    }

    private final void r(Intent intent) {
        if (v11.a("android.intent.action.SEARCH", intent.getAction())) {
            String stringExtra = intent.getStringExtra("query");
            if (stringExtra != null) {
                int length = stringExtra.length() - 1;
                int i = 0;
                boolean z = false;
                while (i <= length) {
                    boolean z2 = v11.g(stringExtra.charAt(!z ? i : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z2) {
                        i++;
                    } else {
                        z = true;
                    }
                }
                stringExtra = stringExtra.subSequence(i, length + 1).toString();
            }
            this.p.b(stringExtra);
        }
    }

    private final Object s(Bundle bundle, n70 n70Var) {
        Object a = this.q.a(new InterfaceC0144a.C0145a(R.id.content, of1.j() ? R.id.nav_tablet_channels : R.id.nav_chat_dialogs_mt5, bundle), n70Var);
        return a == w11.c() ? a : qu2.a;
    }

    public final re2 o() {
        return this.r;
    }

    public final t21 p(Intent intent) {
        t21 b2;
        b2 = oh.b(yx2.a(this), null, null, new b(intent, this, null), 3, null);
        return b2;
    }
}
