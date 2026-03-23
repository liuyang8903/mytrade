package defpackage;

import defpackage.rc1;
import java.util.Iterator;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class rc1 implements pc1 {
    private final Matcher a;
    private final CharSequence b;
    private final oc1 c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a extends e implements oc1 {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final nc1 m(a aVar, int i) {
            return aVar.get(i);
        }

        @Override // defpackage.e, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof nc1) {
                return l((nc1) obj);
            }
            return false;
        }

        @Override // defpackage.oc1
        public nc1 get(int i) {
            t11 h;
            h = v32.h(rc1.this.d(), i);
            if (h.f().intValue() < 0) {
                return null;
            }
            String group = rc1.this.d().group(i);
            v11.d(group, "group(...)");
            return new nc1(group, h);
        }

        @Override // defpackage.e
        public int h() {
            return rc1.this.d().groupCount() + 1;
        }

        @Override // defpackage.e, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return wb2.o(j10.L(j10.i(this)), new lr0() { // from class: qc1
                @Override // defpackage.lr0
                public final Object g(Object obj) {
                    nc1 m;
                    m = rc1.a.m(rc1.a.this, ((Integer) obj).intValue());
                    return m;
                }
            }).iterator();
        }

        public /* bridge */ boolean l(nc1 nc1Var) {
            return super.contains(nc1Var);
        }
    }

    public rc1(Matcher matcher, CharSequence charSequence) {
        v11.e(matcher, "matcher");
        v11.e(charSequence, "input");
        this.a = matcher;
        this.b = charSequence;
        this.c = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MatchResult d() {
        return this.a;
    }

    @Override // defpackage.pc1
    public oc1 a() {
        return this.c;
    }

    @Override // defpackage.pc1
    public t11 b() {
        t11 g;
        g = v32.g(d());
        return g;
    }

    @Override // defpackage.pc1
    public pc1 next() {
        pc1 e;
        int end = d().end() + (d().end() == d().start() ? 1 : 0);
        if (end > this.b.length()) {
            return null;
        }
        Matcher matcher = this.a.pattern().matcher(this.b);
        v11.d(matcher, "matcher(...)");
        e = v32.e(matcher, end, this.b);
        return e;
    }
}
