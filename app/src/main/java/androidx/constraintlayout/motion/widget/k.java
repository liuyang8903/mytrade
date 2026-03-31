package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.Xml;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.motion.widget.i;
import androidx.constraintlayout.motion.widget.k;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import defpackage.aj0;
import defpackage.gc0;
import defpackage.k91;
import defpackage.oa2;
import defpackage.yb2;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class k {
    private static String w = "ViewTransition";
    private int a;
    int e;
    c f;
    c.a g;
    private int j;
    private String k;
    Context o;
    private int b = -1;
    private boolean c = false;
    private int d = 0;
    private int h = -1;
    private int i = -1;
    private int l = 0;
    private String m = null;
    private int n = -1;
    private int p = -1;
    private int q = -1;
    private int r = -1;
    private int s = -1;
    private int t = -1;
    private int u = -1;
    private int v = -1;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements Interpolator {
        final /* synthetic */ aj0 a;

        a(aj0 aj0Var) {
            this.a = aj0Var;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return (float) this.a.a(f);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class b {
        private final int a;
        private final int b;
        long c;
        g d;
        int e;
        int f;
        l h;
        Interpolator i;
        float k;
        float l;
        long m;
        boolean o;
        k91 g = new k91();
        boolean j = false;
        Rect n = new Rect();

        b(l lVar, g gVar, int i, int i2, int i3, Interpolator interpolator, int i4, int i5) {
            this.o = false;
            this.h = lVar;
            this.d = gVar;
            this.e = i;
            this.f = i2;
            long nanoTime = System.nanoTime();
            this.c = nanoTime;
            this.m = nanoTime;
            this.h.b(this);
            this.i = interpolator;
            this.a = i4;
            this.b = i5;
            if (i3 == 3) {
                this.o = true;
            }
            this.l = i == 0 ? Float.MAX_VALUE : 1.0f / i;
            a();
        }

        void a() {
            if (this.j) {
                c();
            } else {
                b();
            }
        }

        void b() {
            long nanoTime = System.nanoTime();
            long j = nanoTime - this.m;
            this.m = nanoTime;
            float f = this.k + (((float) (j * 1.0E-6d)) * this.l);
            this.k = f;
            if (f >= 1.0f) {
                this.k = 1.0f;
            }
            Interpolator interpolator = this.i;
            float interpolation = interpolator == null ? this.k : interpolator.getInterpolation(this.k);
            g gVar = this.d;
            boolean x = gVar.x(gVar.b, interpolation, nanoTime, this.g);
            if (this.k >= 1.0f) {
                if (this.a != -1) {
                    this.d.v().setTag(this.a, Long.valueOf(System.nanoTime()));
                }
                if (this.b != -1) {
                    this.d.v().setTag(this.b, null);
                }
                if (!this.o) {
                    this.h.g(this);
                }
            }
            if (this.k < 1.0f || x) {
                this.h.e();
            }
        }

        void c() {
            long nanoTime = System.nanoTime();
            long j = nanoTime - this.m;
            this.m = nanoTime;
            float f = this.k - (((float) (j * 1.0E-6d)) * this.l);
            this.k = f;
            if (f < 0.0f) {
                this.k = 0.0f;
            }
            Interpolator interpolator = this.i;
            float interpolation = interpolator == null ? this.k : interpolator.getInterpolation(this.k);
            g gVar = this.d;
            boolean x = gVar.x(gVar.b, interpolation, nanoTime, this.g);
            if (this.k <= 0.0f) {
                if (this.a != -1) {
                    this.d.v().setTag(this.a, Long.valueOf(System.nanoTime()));
                }
                if (this.b != -1) {
                    this.d.v().setTag(this.b, null);
                }
                this.h.g(this);
            }
            if (this.k > 0.0f || x) {
                this.h.e();
            }
        }

        public void d(int i, float f, float f2) {
            if (i == 1) {
                if (this.j) {
                    return;
                }
                e(true);
            } else {
                if (i != 2) {
                    return;
                }
                this.d.v().getHitRect(this.n);
                if (this.n.contains((int) f, (int) f2) || this.j) {
                    return;
                }
                e(true);
            }
        }

        void e(boolean z) {
            int i;
            this.j = z;
            if (z && (i = this.f) != -1) {
                this.l = i == 0 ? Float.MAX_VALUE : 1.0f / i;
            }
            this.h.e();
            this.m = System.nanoTime();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0064, code lost:
    
        if (r0.equals("CustomMethod") != false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    k(android.content.Context r5, org.xmlpull.v1.XmlPullParser r6) {
        /*
            r4 = this;
            r4.<init>()
            r0 = -1
            r4.b = r0
            r1 = 0
            r4.c = r1
            r4.d = r1
            r4.h = r0
            r4.i = r0
            r4.l = r1
            r1 = 0
            r4.m = r1
            r4.n = r0
            r4.p = r0
            r4.q = r0
            r4.r = r0
            r4.s = r0
            r4.t = r0
            r4.u = r0
            r4.v = r0
            r4.o = r5
            int r0 = r6.getEventType()     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
        L2a:
            r1 = 1
            if (r0 == r1) goto Ldb
            r1 = 2
            java.lang.String r2 = "ViewTransition"
            if (r0 == r1) goto L49
            r1 = 3
            if (r0 == r1) goto L37
            goto Lce
        L37:
            java.lang.String r0 = r6.getName()     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            boolean r0 = r2.equals(r0)     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            if (r0 == 0) goto Lce
            goto Ldb
        L43:
            r5 = move-exception
            goto Ld4
        L46:
            r5 = move-exception
            goto Ld8
        L49:
            java.lang.String r0 = r6.getName()     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            int r1 = r0.hashCode()     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            switch(r1) {
                case -1962203927: goto L88;
                case -1239391468: goto L78;
                case 61998586: goto L6e;
                case 366511058: goto L5e;
                case 1791837707: goto L55;
                default: goto L54;
            }     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
        L54:
            goto L97
        L55:
            java.lang.String r1 = "CustomAttribute"
            boolean r1 = r0.equals(r1)     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            if (r1 == 0) goto L97
            goto L66
        L5e:
            java.lang.String r1 = "CustomMethod"
            boolean r1 = r0.equals(r1)     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            if (r1 == 0) goto L97
        L66:
            androidx.constraintlayout.widget.c$a r0 = r4.g     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            java.util.HashMap r0 = r0.g     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            androidx.constraintlayout.widget.a.g(r5, r6, r0)     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            goto Lce
        L6e:
            boolean r1 = r0.equals(r2)     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            if (r1 == 0) goto L97
            r4.k(r5, r6)     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            goto Lce
        L78:
            java.lang.String r1 = "KeyFrameSet"
            boolean r1 = r0.equals(r1)     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            if (r1 == 0) goto L97
            androidx.constraintlayout.motion.widget.c r0 = new androidx.constraintlayout.motion.widget.c     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            r0.<init>(r5, r6)     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            r4.f = r0     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            goto Lce
        L88:
            java.lang.String r1 = "ConstraintOverride"
            boolean r1 = r0.equals(r1)     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            if (r1 == 0) goto L97
            androidx.constraintlayout.widget.c$a r0 = androidx.constraintlayout.widget.c.m(r5, r6)     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            r4.g = r0     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            goto Lce
        L97:
            java.lang.String r1 = androidx.constraintlayout.motion.widget.k.w     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            r2.<init>()     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            java.lang.String r3 = defpackage.gc0.a()     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            r2.append(r3)     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            java.lang.String r3 = " unknown tag "
            r2.append(r3)     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            r2.append(r0)     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            java.lang.String r0 = r2.toString()     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            android.util.Log.e(r1, r0)     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            java.lang.String r0 = androidx.constraintlayout.motion.widget.k.w     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            r1.<init>()     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            java.lang.String r2 = ".xml:"
            r1.append(r2)     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            int r2 = r6.getLineNumber()     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            r1.append(r2)     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            java.lang.String r1 = r1.toString()     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            android.util.Log.e(r0, r1)     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
        Lce:
            int r0 = r6.next()     // Catch: java.io.IOException -> L43 org.xmlpull.v1.XmlPullParserException -> L46
            goto L2a
        Ld4:
            r5.printStackTrace()
            goto Ldb
        Ld8:
            r5.printStackTrace()
        Ldb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.k.<init>(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    public static /* synthetic */ void a(k kVar, View[] viewArr) {
        if (kVar.p != -1) {
            for (View view : viewArr) {
                view.setTag(kVar.p, Long.valueOf(System.nanoTime()));
            }
        }
        if (kVar.q != -1) {
            for (View view2 : viewArr) {
                view2.setTag(kVar.q, null);
            }
        }
    }

    private void k(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), yb2.Ma);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == yb2.Na) {
                this.a = obtainStyledAttributes.getResourceId(index, this.a);
            } else if (index == yb2.Va) {
                if (MotionLayout.o1) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, this.j);
                    this.j = resourceId;
                    if (resourceId == -1) {
                        this.k = obtainStyledAttributes.getString(index);
                    }
                } else if (obtainStyledAttributes.peekValue(index).type == 3) {
                    this.k = obtainStyledAttributes.getString(index);
                } else {
                    this.j = obtainStyledAttributes.getResourceId(index, this.j);
                }
            } else if (index == yb2.Wa) {
                this.b = obtainStyledAttributes.getInt(index, this.b);
            } else if (index == yb2.Za) {
                this.c = obtainStyledAttributes.getBoolean(index, this.c);
            } else if (index == yb2.Xa) {
                this.d = obtainStyledAttributes.getInt(index, this.d);
            } else if (index == yb2.Ra) {
                this.h = obtainStyledAttributes.getInt(index, this.h);
            } else if (index == yb2.ab) {
                this.i = obtainStyledAttributes.getInt(index, this.i);
            } else if (index == yb2.bb) {
                this.e = obtainStyledAttributes.getInt(index, this.e);
            } else if (index == yb2.Ua) {
                int i2 = obtainStyledAttributes.peekValue(index).type;
                if (i2 == 1) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, -1);
                    this.n = resourceId2;
                    if (resourceId2 != -1) {
                        this.l = -2;
                    }
                } else if (i2 == 3) {
                    String string = obtainStyledAttributes.getString(index);
                    this.m = string;
                    if (string == null || string.indexOf("/") <= 0) {
                        this.l = -1;
                    } else {
                        this.n = obtainStyledAttributes.getResourceId(index, -1);
                        this.l = -2;
                    }
                } else {
                    this.l = obtainStyledAttributes.getInteger(index, this.l);
                }
            } else if (index == yb2.Ya) {
                this.p = obtainStyledAttributes.getResourceId(index, this.p);
            } else if (index == yb2.Qa) {
                this.q = obtainStyledAttributes.getResourceId(index, this.q);
            } else if (index == yb2.Ta) {
                this.r = obtainStyledAttributes.getResourceId(index, this.r);
            } else if (index == yb2.Sa) {
                this.s = obtainStyledAttributes.getResourceId(index, this.s);
            } else if (index == yb2.Pa) {
                this.u = obtainStyledAttributes.getResourceId(index, this.u);
            } else if (index == yb2.Oa) {
                this.t = obtainStyledAttributes.getInteger(index, this.t);
            }
        }
        obtainStyledAttributes.recycle();
    }

    private void m(i.b bVar, View view) {
        int i = this.h;
        if (i != -1) {
            bVar.E(i);
        }
        bVar.H(this.d);
        bVar.F(this.l, this.m, this.n);
        int id = view.getId();
        c cVar = this.f;
        if (cVar != null) {
            ArrayList d = cVar.d(-1);
            c cVar2 = new c();
            int size = d.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = d.get(i2);
                i2++;
                cVar2.c(((androidx.constraintlayout.motion.widget.a) obj).clone().i(id));
            }
            bVar.t(cVar2);
        }
    }

    void b(l lVar, MotionLayout motionLayout, View view) {
        g gVar = new g(view);
        gVar.A(view);
        this.f.a(gVar);
        gVar.H(motionLayout.getWidth(), motionLayout.getHeight(), this.h, System.nanoTime());
        new b(lVar, gVar, this.h, this.i, this.b, f(motionLayout.getContext()), this.p, this.q);
    }

    void c(l lVar, MotionLayout motionLayout, int i, androidx.constraintlayout.widget.c cVar, final View... viewArr) {
        if (this.c) {
            return;
        }
        int i2 = this.e;
        if (i2 == 2) {
            b(lVar, motionLayout, viewArr[0]);
            return;
        }
        if (i2 == 1) {
            for (int i3 : motionLayout.getConstraintSetIds()) {
                if (i3 != i) {
                    androidx.constraintlayout.widget.c p0 = motionLayout.p0(i3);
                    for (View view : viewArr) {
                        c.a v = p0.v(view.getId());
                        c.a aVar = this.g;
                        if (aVar != null) {
                            aVar.d(v);
                            v.g.putAll(this.g.g);
                        }
                    }
                }
            }
        }
        androidx.constraintlayout.widget.c cVar2 = new androidx.constraintlayout.widget.c();
        cVar2.p(cVar);
        for (View view2 : viewArr) {
            c.a v2 = cVar2.v(view2.getId());
            c.a aVar2 = this.g;
            if (aVar2 != null) {
                aVar2.d(v2);
                v2.g.putAll(this.g.g);
            }
        }
        motionLayout.N0(i, cVar2);
        int i4 = oa2.b;
        motionLayout.N0(i4, cVar);
        motionLayout.B0(i4, -1, -1);
        i.b bVar = new i.b(-1, motionLayout.K, i4, i);
        for (View view3 : viewArr) {
            m(bVar, view3);
        }
        motionLayout.setTransition(bVar);
        motionLayout.H0(new Runnable() { // from class: lc3
            @Override // java.lang.Runnable
            public final void run() {
                k.a(k.this, viewArr);
            }
        });
    }

    boolean d(View view) {
        int i = this.r;
        boolean z = i == -1 || view.getTag(i) != null;
        int i2 = this.s;
        return z && (i2 == -1 || view.getTag(i2) == null);
    }

    int e() {
        return this.a;
    }

    Interpolator f(Context context) {
        int i = this.l;
        if (i == -2) {
            return AnimationUtils.loadInterpolator(context, this.n);
        }
        if (i == -1) {
            return new a(aj0.c(this.m));
        }
        if (i == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i == 1) {
            return new AccelerateInterpolator();
        }
        if (i == 2) {
            return new DecelerateInterpolator();
        }
        if (i == 4) {
            return new BounceInterpolator();
        }
        if (i == 5) {
            return new OvershootInterpolator();
        }
        if (i != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    public int g() {
        return this.t;
    }

    public int h() {
        return this.u;
    }

    public int i() {
        return this.b;
    }

    boolean j(View view) {
        String str;
        if (view == null) {
            return false;
        }
        if ((this.j == -1 && this.k == null) || !d(view)) {
            return false;
        }
        if (view.getId() == this.j) {
            return true;
        }
        return this.k != null && (view.getLayoutParams() instanceof ConstraintLayout.LayoutParams) && (str = ((ConstraintLayout.LayoutParams) view.getLayoutParams()).b0) != null && str.matches(this.k);
    }

    boolean l(int i) {
        int i2 = this.b;
        return i2 == 1 ? i == 0 : i2 == 2 ? i == 1 : i2 == 3 && i == 0;
    }

    public String toString() {
        return "ViewTransition(" + gc0.c(this.o, this.a) + ")";
    }
}
