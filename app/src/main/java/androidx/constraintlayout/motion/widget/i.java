package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import defpackage.e12;
import defpackage.ia0;
import defpackage.o22;
import defpackage.uh2;
import defpackage.vg0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.metaquotes.channels.ChatMessage;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class i {
    private final MotionLayout a;
    private MotionEvent n;
    private MotionLayout.f p;
    private boolean q;
    float r;
    float s;
    uh2 b = null;
    b c = null;
    private boolean d = false;
    private ArrayList e = new ArrayList();
    private b f = null;
    private ArrayList g = new ArrayList();
    private SparseArray h = new SparseArray();
    private HashMap i = new HashMap();
    private SparseIntArray j = new SparseIntArray();
    private boolean k = false;
    private int l = 400;
    private int m = 0;
    private boolean o = false;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements Interpolator {
        final /* synthetic */ vg0 a;

        a(vg0 vg0Var) {
            this.a = vg0Var;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return (float) this.a.a(f);
        }
    }

    i(Context context, MotionLayout motionLayout, int i) {
        this.a = motionLayout;
        C(context, i);
        SparseArray sparseArray = this.h;
        int i2 = e12.a;
        sparseArray.put(i2, new androidx.constraintlayout.widget.c());
        this.i.put("motion_base", Integer.valueOf(i2));
    }

    private boolean A(int i) {
        int i2 = this.j.get(i);
        int size = this.j.size();
        while (i2 > 0) {
            if (i2 == i) {
                return true;
            }
            int i3 = size - 1;
            if (size < 0) {
                return true;
            }
            i2 = this.j.get(i2);
            size = i3;
        }
        return false;
    }

    private boolean B() {
        return this.p != null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void C(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            b bVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    if (this.k) {
                        System.out.println("parsing = " + name);
                    }
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                D(context, xml);
                                break;
                            }
                            Log.v("MotionScene", "WARNING UNKNOWN ATTRIBUTE " + name);
                            break;
                        case -1239391468:
                            if (name.equals("KeyFrameSet")) {
                                bVar.k.add(new d(context, xml));
                                break;
                            }
                            Log.v("MotionScene", "WARNING UNKNOWN ATTRIBUTE " + name);
                            break;
                        case 269306229:
                            if (name.equals("Transition")) {
                                ArrayList arrayList = this.e;
                                bVar = new b(this, context, xml);
                                arrayList.add(bVar);
                                if (this.c == null && !bVar.b) {
                                    this.c = bVar;
                                    if (bVar.l != null) {
                                        this.c.l.p(this.q);
                                    }
                                }
                                if (bVar.b) {
                                    if (bVar.c == -1) {
                                        this.f = bVar;
                                    } else {
                                        this.g.add(bVar);
                                    }
                                    this.e.remove(bVar);
                                    break;
                                } else {
                                    break;
                                }
                            }
                            Log.v("MotionScene", "WARNING UNKNOWN ATTRIBUTE " + name);
                            break;
                        case 312750793:
                            if (name.equals("OnClick")) {
                                bVar.t(context, xml);
                                break;
                            }
                            Log.v("MotionScene", "WARNING UNKNOWN ATTRIBUTE " + name);
                            break;
                        case 327855227:
                            if (name.equals("OnSwipe")) {
                                if (bVar == null) {
                                    Log.v("MotionScene", " OnSwipe (" + context.getResources().getResourceEntryName(i) + ".xml:" + xml.getLineNumber() + ")");
                                }
                                bVar.l = new l(context, this.a, xml);
                                break;
                            }
                            Log.v("MotionScene", "WARNING UNKNOWN ATTRIBUTE " + name);
                            break;
                        case 793277014:
                            if (name.equals("MotionScene")) {
                                E(context, xml);
                                break;
                            }
                            Log.v("MotionScene", "WARNING UNKNOWN ATTRIBUTE " + name);
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                this.b = new uh2(context, xml);
                                break;
                            }
                            Log.v("MotionScene", "WARNING UNKNOWN ATTRIBUTE " + name);
                            break;
                        default:
                            Log.v("MotionScene", "WARNING UNKNOWN ATTRIBUTE " + name);
                            break;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    private void D(Context context, XmlPullParser xmlPullParser) {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.B(false);
        int attributeCount = xmlPullParser.getAttributeCount();
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < attributeCount; i3++) {
            String attributeName = xmlPullParser.getAttributeName(i3);
            String attributeValue = xmlPullParser.getAttributeValue(i3);
            if (this.k) {
                System.out.println("id string = " + attributeValue);
            }
            attributeName.getClass();
            if (attributeName.equals("deriveConstraintsFrom")) {
                i2 = o(context, attributeValue);
            } else if (attributeName.equals("id")) {
                i = o(context, attributeValue);
                this.i.put(P(attributeValue), Integer.valueOf(i));
            }
        }
        if (i != -1) {
            if (this.a.i0 != 0) {
                cVar.C(true);
            }
            cVar.w(context, xmlPullParser);
            if (i2 != -1) {
                this.j.put(i, i2);
            }
            this.h.put(i, cVar);
        }
    }

    private void E(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), o22.n5);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == o22.o5) {
                this.l = obtainStyledAttributes.getInt(index, this.l);
            } else if (index == o22.p5) {
                this.m = obtainStyledAttributes.getInteger(index, 0);
            }
        }
        obtainStyledAttributes.recycle();
    }

    private void I(int i) {
        int i2 = this.j.get(i);
        if (i2 > 0) {
            I(this.j.get(i));
            androidx.constraintlayout.widget.c cVar = (androidx.constraintlayout.widget.c) this.h.get(i);
            androidx.constraintlayout.widget.c cVar2 = (androidx.constraintlayout.widget.c) this.h.get(i2);
            if (cVar2 != null) {
                cVar.A(cVar2);
                this.j.put(i, -1);
            } else {
                Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + ia0.b(this.a.getContext(), i2));
            }
        }
    }

    public static String P(String str) {
        if (str == null) {
            return "";
        }
        int indexOf = str.indexOf(47);
        return indexOf < 0 ? str : str.substring(indexOf + 1);
    }

    private int o(Context context, String str) {
        int i;
        if (str.contains("/")) {
            i = context.getResources().getIdentifier(str.substring(str.indexOf(47) + 1), "id", context.getPackageName());
            if (this.k) {
                System.out.println("id getMap res = " + i);
            }
        } else {
            i = -1;
        }
        if (i == -1) {
            if (str.length() > 1) {
                return Integer.parseInt(str.substring(1));
            }
            Log.e("MotionScene", "error in parsing id");
        }
        return i;
    }

    private int v(int i) {
        int c;
        uh2 uh2Var = this.b;
        return (uh2Var == null || (c = uh2Var.c(i, -1, -1)) == -1) ? i : c;
    }

    void F(float f, float f2) {
        b bVar = this.c;
        if (bVar == null || bVar.l == null) {
            return;
        }
        this.c.l.m(f, f2);
    }

    void G(float f, float f2) {
        b bVar = this.c;
        if (bVar == null || bVar.l == null) {
            return;
        }
        this.c.l.n(f, f2);
    }

    void H(MotionEvent motionEvent, int i, MotionLayout motionLayout) {
        MotionLayout.f fVar;
        MotionEvent motionEvent2;
        RectF rectF = new RectF();
        if (this.p == null) {
            this.p = this.a.j0();
        }
        this.p.b(motionEvent);
        if (i != -1) {
            int action = motionEvent.getAction();
            boolean z = false;
            if (action == 0) {
                this.r = motionEvent.getRawX();
                this.s = motionEvent.getRawY();
                this.n = motionEvent;
                if (this.c.l != null) {
                    RectF e = this.c.l.e(this.a, rectF);
                    if (e != null && !e.contains(this.n.getX(), this.n.getY())) {
                        this.n = null;
                        return;
                    }
                    RectF j = this.c.l.j(this.a, rectF);
                    if (j == null || j.contains(this.n.getX(), this.n.getY())) {
                        this.o = false;
                    } else {
                        this.o = true;
                    }
                    this.c.l.o(this.r, this.s);
                    return;
                }
                return;
            }
            if (action == 2) {
                float rawY = motionEvent.getRawY() - this.s;
                float rawX = motionEvent.getRawX() - this.r;
                if ((rawX == 0.0d && rawY == 0.0d) || (motionEvent2 = this.n) == null) {
                    return;
                }
                b g = g(i, rawX, rawY, motionEvent2);
                if (g != null) {
                    motionLayout.setTransition(g);
                    RectF j2 = this.c.l.j(this.a, rectF);
                    if (j2 != null && !j2.contains(this.n.getX(), this.n.getY())) {
                        z = true;
                    }
                    this.o = z;
                    this.c.l.q(this.r, this.s);
                }
            }
        }
        b bVar = this.c;
        if (bVar != null && bVar.l != null && !this.o) {
            this.c.l.l(motionEvent, this.p, i, this);
        }
        this.r = motionEvent.getRawX();
        this.s = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (fVar = this.p) == null) {
            return;
        }
        fVar.a();
        this.p = null;
        int i2 = motionLayout.N;
        if (i2 != -1) {
            f(motionLayout, i2);
        }
    }

    void J(MotionLayout motionLayout) {
        for (int i = 0; i < this.h.size(); i++) {
            int keyAt = this.h.keyAt(i);
            if (A(keyAt)) {
                Log.e("MotionScene", "Cannot be derived from yourself");
                return;
            }
            I(keyAt);
        }
        for (int i2 = 0; i2 < this.h.size(); i2++) {
            ((androidx.constraintlayout.widget.c) this.h.valueAt(i2)).z(motionLayout);
        }
    }

    public void K(int i) {
        b bVar = this.c;
        if (bVar != null) {
            bVar.E(i);
        } else {
            this.l = i;
        }
    }

    public void L(boolean z) {
        this.q = z;
        b bVar = this.c;
        if (bVar == null || bVar.l == null) {
            return;
        }
        this.c.l.p(this.q);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
    
        if (r2 != (-1)) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void M(int r10, int r11) {
        /*
            r9 = this;
            uh2 r0 = r9.b
            r1 = -1
            if (r0 == 0) goto L18
            int r0 = r0.c(r10, r1, r1)
            if (r0 == r1) goto Lc
            goto Ld
        Lc:
            r0 = r10
        Ld:
            uh2 r2 = r9.b
            int r2 = r2.c(r11, r1, r1)
            if (r2 == r1) goto L16
            goto L1a
        L16:
            r2 = r11
            goto L1a
        L18:
            r0 = r10
            goto L16
        L1a:
            java.util.ArrayList r3 = r9.e
            int r4 = r3.size()
            r5 = 0
            r6 = 0
        L22:
            if (r6 >= r4) goto L5a
            java.lang.Object r7 = r3.get(r6)
            int r6 = r6 + 1
            androidx.constraintlayout.motion.widget.i$b r7 = (androidx.constraintlayout.motion.widget.i.b) r7
            int r8 = androidx.constraintlayout.motion.widget.i.b.a(r7)
            if (r8 != r2) goto L38
            int r8 = androidx.constraintlayout.motion.widget.i.b.c(r7)
            if (r8 == r0) goto L44
        L38:
            int r8 = androidx.constraintlayout.motion.widget.i.b.a(r7)
            if (r8 != r11) goto L22
            int r8 = androidx.constraintlayout.motion.widget.i.b.c(r7)
            if (r8 != r10) goto L22
        L44:
            r9.c = r7
            if (r7 == 0) goto L59
            androidx.constraintlayout.motion.widget.l r10 = androidx.constraintlayout.motion.widget.i.b.m(r7)
            if (r10 == 0) goto L59
            androidx.constraintlayout.motion.widget.i$b r10 = r9.c
            androidx.constraintlayout.motion.widget.l r10 = androidx.constraintlayout.motion.widget.i.b.m(r10)
            boolean r11 = r9.q
            r10.p(r11)
        L59:
            return
        L5a:
            androidx.constraintlayout.motion.widget.i$b r10 = r9.f
            java.util.ArrayList r3 = r9.g
            int r4 = r3.size()
        L62:
            if (r5 >= r4) goto L74
            java.lang.Object r6 = r3.get(r5)
            int r5 = r5 + 1
            androidx.constraintlayout.motion.widget.i$b r6 = (androidx.constraintlayout.motion.widget.i.b) r6
            int r7 = androidx.constraintlayout.motion.widget.i.b.a(r6)
            if (r7 != r11) goto L62
            r10 = r6
            goto L62
        L74:
            androidx.constraintlayout.motion.widget.i$b r11 = new androidx.constraintlayout.motion.widget.i$b
            r11.<init>(r9, r10)
            androidx.constraintlayout.motion.widget.i.b.d(r11, r0)
            androidx.constraintlayout.motion.widget.i.b.b(r11, r2)
            if (r0 == r1) goto L86
            java.util.ArrayList r10 = r9.e
            r10.add(r11)
        L86:
            r9.c = r11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.i.M(int, int):void");
    }

    public void N(b bVar) {
        this.c = bVar;
        if (bVar == null || bVar.l == null) {
            return;
        }
        this.c.l.p(this.q);
    }

    void O() {
        b bVar = this.c;
        if (bVar == null || bVar.l == null) {
            return;
        }
        this.c.l.r();
    }

    boolean Q() {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((b) obj).l != null) {
                return true;
            }
        }
        b bVar = this.c;
        return (bVar == null || bVar.l == null) ? false : true;
    }

    public void e(MotionLayout motionLayout, int i) {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            b bVar = (b) obj;
            if (bVar.m.size() > 0) {
                ArrayList arrayList2 = bVar.m;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    ((b.a) obj2).c(motionLayout);
                }
            }
        }
        ArrayList arrayList3 = this.g;
        int size3 = arrayList3.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList3.get(i4);
            i4++;
            b bVar2 = (b) obj3;
            if (bVar2.m.size() > 0) {
                ArrayList arrayList4 = bVar2.m;
                int size4 = arrayList4.size();
                int i5 = 0;
                while (i5 < size4) {
                    Object obj4 = arrayList4.get(i5);
                    i5++;
                    ((b.a) obj4).c(motionLayout);
                }
            }
        }
        ArrayList arrayList5 = this.e;
        int size5 = arrayList5.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj5 = arrayList5.get(i6);
            i6++;
            b bVar3 = (b) obj5;
            if (bVar3.m.size() > 0) {
                ArrayList arrayList6 = bVar3.m;
                int size6 = arrayList6.size();
                int i7 = 0;
                while (i7 < size6) {
                    Object obj6 = arrayList6.get(i7);
                    i7++;
                    ((b.a) obj6).a(motionLayout, i, bVar3);
                }
            }
        }
        ArrayList arrayList7 = this.g;
        int size7 = arrayList7.size();
        int i8 = 0;
        while (i8 < size7) {
            Object obj7 = arrayList7.get(i8);
            i8++;
            b bVar4 = (b) obj7;
            if (bVar4.m.size() > 0) {
                ArrayList arrayList8 = bVar4.m;
                int size8 = arrayList8.size();
                int i9 = 0;
                while (i9 < size8) {
                    Object obj8 = arrayList8.get(i9);
                    i9++;
                    ((b.a) obj8).a(motionLayout, i, bVar4);
                }
            }
        }
    }

    boolean f(MotionLayout motionLayout, int i) {
        if (B() || this.d) {
            return false;
        }
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            b bVar = (b) obj;
            if (bVar.n != 0) {
                if (i == bVar.d && (bVar.n == 4 || bVar.n == 2)) {
                    MotionLayout.j jVar = MotionLayout.j.FINISHED;
                    motionLayout.setState(jVar);
                    motionLayout.setTransition(bVar);
                    if (bVar.n == 4) {
                        motionLayout.s0();
                        motionLayout.setState(MotionLayout.j.SETUP);
                        motionLayout.setState(MotionLayout.j.MOVING);
                    } else {
                        motionLayout.setProgress(1.0f);
                        motionLayout.Z(true);
                        motionLayout.setState(MotionLayout.j.SETUP);
                        motionLayout.setState(MotionLayout.j.MOVING);
                        motionLayout.setState(jVar);
                    }
                    return true;
                }
                if (i == bVar.c && (bVar.n == 3 || bVar.n == 1)) {
                    MotionLayout.j jVar2 = MotionLayout.j.FINISHED;
                    motionLayout.setState(jVar2);
                    motionLayout.setTransition(bVar);
                    if (bVar.n == 3) {
                        motionLayout.t0();
                        motionLayout.setState(MotionLayout.j.SETUP);
                        motionLayout.setState(MotionLayout.j.MOVING);
                    } else {
                        motionLayout.setProgress(0.0f);
                        motionLayout.Z(true);
                        motionLayout.setState(MotionLayout.j.SETUP);
                        motionLayout.setState(MotionLayout.j.MOVING);
                        motionLayout.setState(jVar2);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public b g(int i, float f, float f2, MotionEvent motionEvent) {
        if (i == -1) {
            return this.c;
        }
        List<b> z = z(i);
        RectF rectF = new RectF();
        float f3 = 0.0f;
        b bVar = null;
        for (b bVar2 : z) {
            if (!bVar2.o && bVar2.l != null) {
                bVar2.l.p(this.q);
                RectF j = bVar2.l.j(this.a, rectF);
                if (j == null || motionEvent == null || j.contains(motionEvent.getX(), motionEvent.getY())) {
                    RectF j2 = bVar2.l.j(this.a, rectF);
                    if (j2 == null || motionEvent == null || j2.contains(motionEvent.getX(), motionEvent.getY())) {
                        float a2 = bVar2.l.a(f, f2) * (bVar2.c == i ? -1.0f : 1.1f);
                        if (a2 > f3) {
                            bVar = bVar2;
                            f3 = a2;
                        }
                    }
                }
            }
        }
        return bVar;
    }

    public int h() {
        b bVar = this.c;
        if (bVar != null) {
            return bVar.p;
        }
        return -1;
    }

    androidx.constraintlayout.widget.c i(int i) {
        return j(i, -1, -1);
    }

    androidx.constraintlayout.widget.c j(int i, int i2, int i3) {
        int c;
        if (this.k) {
            System.out.println("id " + i);
            System.out.println("size " + this.h.size());
        }
        uh2 uh2Var = this.b;
        if (uh2Var != null && (c = uh2Var.c(i, i2, i3)) != -1) {
            i = c;
        }
        if (this.h.get(i) != null) {
            return (androidx.constraintlayout.widget.c) this.h.get(i);
        }
        Log.e("MotionScene", "Warning could not find ConstraintSet id/" + ia0.b(this.a.getContext(), i) + " In MotionScene");
        SparseArray sparseArray = this.h;
        return (androidx.constraintlayout.widget.c) sparseArray.get(sparseArray.keyAt(0));
    }

    public int[] k() {
        int size = this.h.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = this.h.keyAt(i);
        }
        return iArr;
    }

    public ArrayList l() {
        return this.e;
    }

    public int m() {
        b bVar = this.c;
        return bVar != null ? bVar.h : this.l;
    }

    int n() {
        b bVar = this.c;
        if (bVar == null) {
            return -1;
        }
        return bVar.c;
    }

    public Interpolator p() {
        int i = this.c.e;
        if (i == -2) {
            return AnimationUtils.loadInterpolator(this.a.getContext(), this.c.g);
        }
        if (i == -1) {
            return new a(vg0.c(this.c.f));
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
            return new AnticipateInterpolator();
        }
        if (i != 5) {
            return null;
        }
        return new BounceInterpolator();
    }

    public void q(g gVar) {
        b bVar = this.c;
        int i = 0;
        if (bVar != null) {
            ArrayList arrayList = bVar.k;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((d) obj).a(gVar);
            }
            return;
        }
        b bVar2 = this.f;
        if (bVar2 != null) {
            ArrayList arrayList2 = bVar2.k;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                ((d) obj2).a(gVar);
            }
        }
    }

    float r() {
        b bVar = this.c;
        if (bVar == null || bVar.l == null) {
            return 0.0f;
        }
        return this.c.l.f();
    }

    float s() {
        b bVar = this.c;
        if (bVar == null || bVar.l == null) {
            return 0.0f;
        }
        return this.c.l.g();
    }

    boolean t() {
        b bVar = this.c;
        if (bVar == null || bVar.l == null) {
            return false;
        }
        return this.c.l.h();
    }

    float u(float f, float f2) {
        b bVar = this.c;
        if (bVar == null || bVar.l == null) {
            return 0.0f;
        }
        return this.c.l.i(f, f2);
    }

    public float w() {
        b bVar = this.c;
        if (bVar != null) {
            return bVar.i;
        }
        return 0.0f;
    }

    int x() {
        b bVar = this.c;
        if (bVar == null) {
            return -1;
        }
        return bVar.d;
    }

    public b y(int i) {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            b bVar = (b) obj;
            if (bVar.a == i) {
                return bVar;
            }
        }
        return null;
    }

    public List z(int i) {
        int v = v(i);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            b bVar = (b) obj;
            if (bVar.d == v || bVar.c == v) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class b {
        private int a;
        private boolean b;
        private int c;
        private int d;
        private int e;
        private String f;
        private int g;
        private int h;
        private float i;
        private final i j;
        private ArrayList k;
        private l l;
        private ArrayList m;
        private int n;
        private boolean o;
        private int p;
        private int q;
        private int r;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        static class a implements View.OnClickListener {
            private final b m;
            int n;
            int o;

            public a(Context context, b bVar, XmlPullParser xmlPullParser) {
                this.n = -1;
                this.o = 17;
                this.m = bVar;
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), o22.u5);
                int indexCount = obtainStyledAttributes.getIndexCount();
                for (int i = 0; i < indexCount; i++) {
                    int index = obtainStyledAttributes.getIndex(i);
                    if (index == o22.w5) {
                        this.n = obtainStyledAttributes.getResourceId(index, this.n);
                    } else if (index == o22.v5) {
                        this.o = obtainStyledAttributes.getInt(index, this.o);
                    }
                }
                obtainStyledAttributes.recycle();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r7v4, types: [android.view.View] */
            public void a(MotionLayout motionLayout, int i, b bVar) {
                int i2 = this.n;
                MotionLayout motionLayout2 = motionLayout;
                if (i2 != -1) {
                    motionLayout2 = motionLayout.findViewById(i2);
                }
                if (motionLayout2 == null) {
                    Log.e("MotionScene", "OnClick could not find id " + this.n);
                    return;
                }
                int i3 = bVar.d;
                int i4 = bVar.c;
                if (i3 == -1) {
                    motionLayout2.setOnClickListener(this);
                    return;
                }
                int i5 = this.o;
                boolean z = false;
                boolean z2 = ((i5 & 1) != 0 && i == i3) | ((i5 & 1) != 0 && i == i3) | ((i5 & ChatMessage.NOT_SENT) != 0 && i == i3) | ((i5 & 16) != 0 && i == i4);
                if ((i5 & 4096) != 0 && i == i4) {
                    z = true;
                }
                if (z2 || z) {
                    motionLayout2.setOnClickListener(this);
                }
            }

            boolean b(b bVar, MotionLayout motionLayout) {
                b bVar2 = this.m;
                if (bVar2 == bVar) {
                    return true;
                }
                int i = bVar2.c;
                int i2 = this.m.d;
                if (i2 == -1) {
                    return motionLayout.N != i;
                }
                int i3 = motionLayout.N;
                return i3 == i2 || i3 == i;
            }

            public void c(MotionLayout motionLayout) {
                int i = this.n;
                if (i == -1) {
                    return;
                }
                View findViewById = motionLayout.findViewById(i);
                if (findViewById != null) {
                    findViewById.setOnClickListener(null);
                    return;
                }
                Log.e("MotionScene", " (*)  could not find id " + this.n);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MotionLayout motionLayout = this.m.j.a;
                if (motionLayout.i0()) {
                    if (this.m.d == -1) {
                        int currentState = motionLayout.getCurrentState();
                        if (currentState == -1) {
                            motionLayout.u0(this.m.c);
                            return;
                        }
                        b bVar = new b(this.m.j, this.m);
                        bVar.d = currentState;
                        bVar.c = this.m.c;
                        motionLayout.setTransition(bVar);
                        motionLayout.s0();
                        return;
                    }
                    b bVar2 = this.m.j.c;
                    int i = this.o;
                    boolean z = false;
                    boolean z2 = ((i & 1) == 0 && (i & ChatMessage.NOT_SENT) == 0) ? false : true;
                    boolean z3 = ((i & 16) == 0 && (i & 4096) == 0) ? false : true;
                    if (z2 && z3) {
                        b bVar3 = this.m.j.c;
                        b bVar4 = this.m;
                        if (bVar3 != bVar4) {
                            motionLayout.setTransition(bVar4);
                        }
                        if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                            z = z2;
                            z3 = false;
                        }
                    } else {
                        z = z2;
                    }
                    if (b(bVar2, motionLayout)) {
                        if (z && (this.o & 1) != 0) {
                            motionLayout.setTransition(this.m);
                            motionLayout.s0();
                            return;
                        }
                        if (z3 && (this.o & 16) != 0) {
                            motionLayout.setTransition(this.m);
                            motionLayout.t0();
                        } else if (z && (this.o & ChatMessage.NOT_SENT) != 0) {
                            motionLayout.setTransition(this.m);
                            motionLayout.setProgress(1.0f);
                        } else {
                            if (!z3 || (this.o & 4096) == 0) {
                                return;
                            }
                            motionLayout.setTransition(this.m);
                            motionLayout.setProgress(0.0f);
                        }
                    }
                }
            }
        }

        b(i iVar, b bVar) {
            this.a = -1;
            this.b = false;
            this.c = -1;
            this.d = -1;
            this.e = 0;
            this.f = null;
            this.g = -1;
            this.h = 400;
            this.i = 0.0f;
            this.k = new ArrayList();
            this.l = null;
            this.m = new ArrayList();
            this.n = 0;
            this.o = false;
            this.p = -1;
            this.q = 0;
            this.r = 0;
            this.j = iVar;
            if (bVar != null) {
                this.p = bVar.p;
                this.e = bVar.e;
                this.f = bVar.f;
                this.g = bVar.g;
                this.h = bVar.h;
                this.k = bVar.k;
                this.i = bVar.i;
                this.q = bVar.q;
            }
        }

        private void v(i iVar, Context context, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArray.getIndex(i);
                if (index == o22.t6) {
                    this.c = typedArray.getResourceId(index, this.c);
                    if ("layout".equals(context.getResources().getResourceTypeName(this.c))) {
                        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
                        cVar.v(context, this.c);
                        iVar.h.append(this.c, cVar);
                    }
                } else if (index == o22.u6) {
                    this.d = typedArray.getResourceId(index, this.d);
                    if ("layout".equals(context.getResources().getResourceTypeName(this.d))) {
                        androidx.constraintlayout.widget.c cVar2 = new androidx.constraintlayout.widget.c();
                        cVar2.v(context, this.d);
                        iVar.h.append(this.d, cVar2);
                    }
                } else if (index == o22.x6) {
                    int i2 = typedArray.peekValue(index).type;
                    if (i2 == 1) {
                        int resourceId = typedArray.getResourceId(index, -1);
                        this.g = resourceId;
                        if (resourceId != -1) {
                            this.e = -2;
                        }
                    } else if (i2 == 3) {
                        String string = typedArray.getString(index);
                        this.f = string;
                        if (string.indexOf("/") > 0) {
                            this.g = typedArray.getResourceId(index, -1);
                            this.e = -2;
                        } else {
                            this.e = -1;
                        }
                    } else {
                        this.e = typedArray.getInteger(index, this.e);
                    }
                } else if (index == o22.v6) {
                    this.h = typedArray.getInt(index, this.h);
                } else if (index == o22.z6) {
                    this.i = typedArray.getFloat(index, this.i);
                } else if (index == o22.s6) {
                    this.n = typedArray.getInteger(index, this.n);
                } else if (index == o22.r6) {
                    this.a = typedArray.getResourceId(index, this.a);
                } else if (index == o22.A6) {
                    this.o = typedArray.getBoolean(index, this.o);
                } else if (index == o22.y6) {
                    this.p = typedArray.getInteger(index, -1);
                } else if (index == o22.w6) {
                    this.q = typedArray.getInteger(index, 0);
                } else if (index == o22.B6) {
                    this.r = typedArray.getInteger(index, 0);
                }
            }
            if (this.d == -1) {
                this.b = true;
            }
        }

        private void w(i iVar, Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, o22.q6);
            v(iVar, context, obtainStyledAttributes);
            obtainStyledAttributes.recycle();
        }

        public int A() {
            return this.d;
        }

        public l B() {
            return this.l;
        }

        public boolean C() {
            return !this.o;
        }

        public boolean D(int i) {
            return (i & this.r) != 0;
        }

        public void E(int i) {
            this.h = i;
        }

        public void t(Context context, XmlPullParser xmlPullParser) {
            this.m.add(new a(context, this, xmlPullParser));
        }

        public String u(Context context) {
            String resourceEntryName = this.d == -1 ? "null" : context.getResources().getResourceEntryName(this.d);
            if (this.c == -1) {
                return resourceEntryName + " -> null";
            }
            return resourceEntryName + " -> " + context.getResources().getResourceEntryName(this.c);
        }

        public int x() {
            return this.h;
        }

        public int y() {
            return this.c;
        }

        public int z() {
            return this.q;
        }

        b(i iVar, Context context, XmlPullParser xmlPullParser) {
            this.a = -1;
            this.b = false;
            this.c = -1;
            this.d = -1;
            this.e = 0;
            this.f = null;
            this.g = -1;
            this.h = 400;
            this.i = 0.0f;
            this.k = new ArrayList();
            this.l = null;
            this.m = new ArrayList();
            this.n = 0;
            this.o = false;
            this.p = -1;
            this.q = 0;
            this.r = 0;
            this.h = iVar.l;
            this.q = iVar.m;
            this.j = iVar;
            w(iVar, context, Xml.asAttributeSet(xmlPullParser));
        }
    }
}
