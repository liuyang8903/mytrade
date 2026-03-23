package defpackage;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.appcompat.widget.v;
import defpackage.mf0;
import defpackage.th2;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class g5 extends th2 implements up2 {
    private c A;
    private g B;
    private int C;
    private int D;
    private boolean E;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class b extends g {
        private final Animatable a;

        b(Animatable animatable) {
            super();
            this.a = animatable;
        }

        @Override // g5.g
        public void c() {
            this.a.start();
        }

        @Override // g5.g
        public void d() {
            this.a.stop();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class c extends th2.a {
        w91 K;
        ug2 L;

        c(c cVar, g5 g5Var, Resources resources) {
            super(cVar, g5Var, resources);
            if (cVar != null) {
                this.K = cVar.K;
                this.L = cVar.L;
            } else {
                this.K = new w91();
                this.L = new ug2();
            }
        }

        private static long D(int i, int i2) {
            return i2 | (i << 32);
        }

        int B(int[] iArr, Drawable drawable, int i) {
            int z = super.z(iArr, drawable);
            this.L.o(z, Integer.valueOf(i));
            return z;
        }

        int C(int i, int i2, Drawable drawable, boolean z) {
            int a = super.a(drawable);
            long D = D(i, i2);
            long j = z ? 8589934592L : 0L;
            long j2 = a;
            this.K.b(D, Long.valueOf(j2 | j));
            if (z) {
                this.K.b(D(i2, i), Long.valueOf(4294967296L | j2 | j));
            }
            return a;
        }

        int E(int i) {
            if (i < 0) {
                return 0;
            }
            return ((Integer) this.L.h(i, 0)).intValue();
        }

        int F(int[] iArr) {
            int A = super.A(iArr);
            return A >= 0 ? A : super.A(StateSet.WILD_CARD);
        }

        int G(int i, int i2) {
            return (int) ((Long) this.K.h(D(i, i2), -1L)).longValue();
        }

        boolean H(int i, int i2) {
            return (((Long) this.K.h(D(i, i2), -1L)).longValue() & 4294967296L) != 0;
        }

        boolean I(int i, int i2) {
            return (((Long) this.K.h(D(i, i2), -1L)).longValue() & 8589934592L) != 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new g5(this, null);
        }

        @Override // th2.a, mf0.d
        void r() {
            this.K = this.K.clone();
            this.L = this.L.clone();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new g5(this, resources);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class d extends g {
        private final j5 a;

        d(j5 j5Var) {
            super();
            this.a = j5Var;
        }

        @Override // g5.g
        public void c() {
            this.a.start();
        }

        @Override // g5.g
        public void d() {
            this.a.stop();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class e extends g {
        private final ObjectAnimator a;
        private final boolean b;

        e(AnimationDrawable animationDrawable, boolean z, boolean z2) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i = z ? numberOfFrames - 1 : 0;
            int i2 = z ? 0 : numberOfFrames - 1;
            f fVar = new f(animationDrawable, z);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, i2);
            ofInt.setAutoCancel(true);
            ofInt.setDuration(fVar.a());
            ofInt.setInterpolator(fVar);
            this.b = z2;
            this.a = ofInt;
        }

        @Override // g5.g
        public boolean a() {
            return this.b;
        }

        @Override // g5.g
        public void b() {
            this.a.reverse();
        }

        @Override // g5.g
        public void c() {
            this.a.start();
        }

        @Override // g5.g
        public void d() {
            this.a.cancel();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class f implements TimeInterpolator {
        private int[] a;
        private int b;
        private int c;

        f(AnimationDrawable animationDrawable, boolean z) {
            b(animationDrawable, z);
        }

        int a() {
            return this.c;
        }

        int b(AnimationDrawable animationDrawable, boolean z) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.b = numberOfFrames;
            int[] iArr = this.a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.a = new int[numberOfFrames];
            }
            int[] iArr2 = this.a;
            int i = 0;
            for (int i2 = 0; i2 < numberOfFrames; i2++) {
                int duration = animationDrawable.getDuration(z ? (numberOfFrames - i2) - 1 : i2);
                iArr2[i2] = duration;
                i += duration;
            }
            this.c = i;
            return i;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            int i = (int) ((f * this.c) + 0.5f);
            int i2 = this.b;
            int[] iArr = this.a;
            int i3 = 0;
            while (i3 < i2) {
                int i4 = iArr[i3];
                if (i < i4) {
                    break;
                }
                i -= i4;
                i3++;
            }
            return (i3 / i2) + (i3 < i2 ? i / this.c : 0.0f);
        }
    }

    public g5() {
        this(null, null);
    }

    public static g5 l(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            g5 g5Var = new g5();
            g5Var.m(context, resources, xmlPullParser, attributeSet, theme);
            return g5Var;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    private void n(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth) {
                if (xmlPullParser.getName().equals("item")) {
                    p(context, resources, xmlPullParser, attributeSet, theme);
                } else if (xmlPullParser.getName().equals("transition")) {
                    q(context, resources, xmlPullParser, attributeSet, theme);
                }
            }
        }
    }

    private void o() {
        onStateChange(getState());
    }

    private int p(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int next;
        TypedArray k = rs2.k(resources, theme, attributeSet, m22.h);
        int resourceId = k.getResourceId(m22.i, 0);
        int resourceId2 = k.getResourceId(m22.j, -1);
        Drawable j = resourceId2 > 0 ? v.h().j(context, resourceId2) : null;
        k.recycle();
        int[] j2 = j(attributeSet);
        if (j == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            j = xmlPullParser.getName().equals("vector") ? zw2.c(resources, xmlPullParser, attributeSet, theme) : q20.a(resources, xmlPullParser, attributeSet, theme);
        }
        if (j != null) {
            return this.A.B(j2, j, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    }

    private int q(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int next;
        TypedArray k = rs2.k(resources, theme, attributeSet, m22.k);
        int resourceId = k.getResourceId(m22.n, -1);
        int resourceId2 = k.getResourceId(m22.m, -1);
        int resourceId3 = k.getResourceId(m22.l, -1);
        Drawable j = resourceId3 > 0 ? v.h().j(context, resourceId3) : null;
        boolean z = k.getBoolean(m22.o, false);
        k.recycle();
        if (j == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            j = xmlPullParser.getName().equals("animated-vector") ? j5.b(context, resources, xmlPullParser, attributeSet, theme) : q20.a(resources, xmlPullParser, attributeSet, theme);
        }
        if (j == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
        }
        if (resourceId != -1 && resourceId2 != -1) {
            return this.A.C(resourceId, resourceId2, j, z);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
    }

    private boolean r(int i) {
        int c2;
        int G;
        g bVar;
        g gVar = this.B;
        if (gVar == null) {
            c2 = c();
        } else {
            if (i == this.C) {
                return true;
            }
            if (i == this.D && gVar.a()) {
                gVar.b();
                this.C = this.D;
                this.D = i;
                return true;
            }
            c2 = this.C;
            gVar.d();
        }
        this.B = null;
        this.D = -1;
        this.C = -1;
        c cVar = this.A;
        int E = cVar.E(c2);
        int E2 = cVar.E(i);
        if (E2 == 0 || E == 0 || (G = cVar.G(E, E2)) < 0) {
            return false;
        }
        boolean I = cVar.I(E, E2);
        g(G);
        Object current = getCurrent();
        if (current instanceof AnimationDrawable) {
            bVar = new e((AnimationDrawable) current, cVar.H(E, E2), I);
        } else {
            if (!(current instanceof j5)) {
                if (current instanceof Animatable) {
                    bVar = new b((Animatable) current);
                }
                return false;
            }
            bVar = new d((j5) current);
        }
        bVar.c();
        this.B = bVar;
        this.D = c2;
        this.C = i;
        return true;
    }

    private void s(TypedArray typedArray) {
        c cVar = this.A;
        cVar.d |= q20.b(typedArray);
        cVar.x(typedArray.getBoolean(m22.d, cVar.i));
        cVar.t(typedArray.getBoolean(m22.e, cVar.l));
        cVar.u(typedArray.getInt(m22.f, cVar.A));
        cVar.v(typedArray.getInt(m22.g, cVar.B));
        setDither(typedArray.getBoolean(m22.b, cVar.x));
    }

    @Override // defpackage.th2, defpackage.mf0
    void h(mf0.d dVar) {
        super.h(dVar);
        if (dVar instanceof c) {
            this.A = (c) dVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // defpackage.mf0, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        g gVar = this.B;
        if (gVar != null) {
            gVar.d();
            this.B = null;
            g(this.C);
            this.C = -1;
            this.D = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // defpackage.mf0
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public c b() {
        return new c(this.A, this, null);
    }

    public void m(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        TypedArray k = rs2.k(resources, theme, attributeSet, m22.a);
        setVisible(k.getBoolean(m22.c, true), true);
        s(k);
        i(resources);
        k.recycle();
        n(context, resources, xmlPullParser, attributeSet, theme);
        o();
    }

    @Override // defpackage.th2, defpackage.mf0, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.E && super.mutate() == this) {
            this.A.r();
            this.E = true;
        }
        return this;
    }

    @Override // defpackage.th2, android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int F = this.A.F(iArr);
        boolean z = F != c() && (r(F) || g(F));
        Drawable current = getCurrent();
        return current != null ? current.setState(iArr) | z : z;
    }

    @Override // defpackage.mf0, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        g gVar = this.B;
        if (gVar != null && (visible || z2)) {
            if (z) {
                gVar.c();
                return visible;
            }
            jumpToCurrentState();
        }
        return visible;
    }

    g5(c cVar, Resources resources) {
        super(null);
        this.C = -1;
        this.D = -1;
        h(new c(cVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static abstract class g {
        private g() {
        }

        public boolean a() {
            return false;
        }

        public abstract void c();

        public abstract void d();

        public void b() {
        }
    }
}
