package defpackage;

import defpackage.yh1;
import java.util.Iterator;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class yh1 implements wh1 {
    private final Matcher a;
    private final CharSequence b;
    private final vh1 c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends e implements vh1 {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final uh1 k(a aVar, int i) {
            return aVar.get(i);
        }

        @Override // defpackage.e, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof uh1) {
                return i((uh1) obj);
            }
            return false;
        }

        @Override // defpackage.vh1
        public uh1 get(int i) {
            e61 h;
            h = nd2.h(yh1.this.d(), i);
            if (h.a().intValue() < 0) {
                return null;
            }
            String group = yh1.this.d().group(i);
            k61.d(group, "group(...)");
            return new uh1(group, h);
        }

        @Override // defpackage.e
        public int getSize() {
            return yh1.this.d().groupCount() + 1;
        }

        public /* bridge */ boolean i(uh1 uh1Var) {
            return super.contains(uh1Var);
        }

        @Override // defpackage.e, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return xm2.t(j20.P(j20.k(this)), new nv0() { // from class: xh1
                @Override // defpackage.nv0
                public final Object invoke(Object obj) {
                    uh1 k;
                    k = yh1.a.k(yh1.a.this, ((Integer) obj).intValue());
                    return k;
                }
            }).iterator();
        }
    }

    public yh1(Matcher matcher, CharSequence charSequence) {
        k61.e(matcher, "matcher");
        k61.e(charSequence, "input");
        this.a = matcher;
        this.b = charSequence;
        this.c = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MatchResult d() {
        return this.a;
    }

    @Override // defpackage.wh1
    public vh1 a() {
        return this.c;
    }

    @Override // defpackage.wh1
    public e61 b() {
        e61 g;
        g = nd2.g(d());
        return g;
    }

    @Override // defpackage.wh1
    public wh1 next() {
        wh1 e;
        int end = d().end() + (d().end() == d().start() ? 1 : 0);
        if (end > this.b.length()) {
            return null;
        }
        Matcher matcher = this.a.pattern().matcher(this.b);
        k61.d(matcher, "matcher(...)");
        e = nd2.e(matcher, end, this.b);
        return e;
    }
}
