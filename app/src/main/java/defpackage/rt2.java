package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import defpackage.jp2;
import java.io.IOException;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class rt2 {
    final int a;
    final jp2 b;
    final int[][] c;
    final jp2[] d;
    final pt2 e;
    final pt2 f;
    final pt2 g;
    final pt2 h;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b {
        private int a;
        private jp2 b;
        private int[][] c;
        private jp2[] d;
        private pt2 e;
        private pt2 f;
        private pt2 g;
        private pt2 h;

        private boolean k(int i, int i2) {
            return (i2 | i) == i;
        }

        private void l(int i, int i2) {
            int[][] iArr = new int[i2][];
            System.arraycopy(this.c, 0, iArr, 0, i);
            this.c = iArr;
            jp2[] jp2VarArr = new jp2[i2];
            System.arraycopy(this.d, 0, jp2VarArr, 0, i);
            this.d = jp2VarArr;
        }

        private void m() {
            this.b = new jp2();
            this.c = new int[10][];
            this.d = new jp2[10];
        }

        public b i(int[] iArr, jp2 jp2Var) {
            int i = this.a;
            if (i == 0 || iArr.length == 0) {
                this.b = jp2Var;
            }
            if (i >= this.c.length) {
                l(i, i + 10);
            }
            int[][] iArr2 = this.c;
            int i2 = this.a;
            iArr2[i2] = iArr;
            this.d[i2] = jp2Var;
            this.a = i2 + 1;
            return this;
        }

        public rt2 j() {
            if (this.a == 0) {
                return null;
            }
            return new rt2(this);
        }

        public b n(pt2 pt2Var, int i) {
            if (k(i, 1)) {
                this.e = pt2Var;
            }
            if (k(i, 2)) {
                this.f = pt2Var;
            }
            if (k(i, 4)) {
                this.g = pt2Var;
            }
            if (k(i, 8)) {
                this.h = pt2Var;
            }
            return this;
        }

        public b(rt2 rt2Var) {
            int i = rt2Var.a;
            this.a = i;
            this.b = rt2Var.b;
            int[][] iArr = rt2Var.c;
            int[][] iArr2 = new int[iArr.length][];
            this.c = iArr2;
            this.d = new jp2[rt2Var.d.length];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(rt2Var.d, 0, this.d, 0, this.a);
            this.e = rt2Var.e;
            this.f = rt2Var.f;
            this.g = rt2Var.g;
            this.h = rt2Var.h;
        }

        public b(jp2 jp2Var) {
            m();
            i(StateSet.WILD_CARD, jp2Var);
        }

        private b(Context context, int i) {
            int next;
            m();
            try {
                XmlResourceParser xml = context.getResources().getXml(i);
                try {
                    AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                    do {
                        next = xml.next();
                        if (next == 2) {
                            break;
                        }
                    } while (next != 1);
                    if (next == 2) {
                        if (xml.getName().equals("selector")) {
                            rt2.g(this, context, xml, asAttributeSet, context.getTheme());
                        }
                        xml.close();
                        return;
                    }
                    throw new XmlPullParserException("No start tag found");
                } catch (Throwable th) {
                    if (xml != null) {
                        try {
                            xml.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
                m();
            }
        }
    }

    public static rt2 b(Context context, TypedArray typedArray, int i) {
        int resourceId = typedArray.getResourceId(i, 0);
        if (resourceId != 0 && Objects.equals(context.getResources().getResourceTypeName(resourceId), "xml")) {
            return new b(context, resourceId).j();
        }
        return null;
    }

    private int e(int[] iArr) {
        int[][] iArr2 = this.c;
        for (int i = 0; i < this.a; i++) {
            if (StateSet.stateSetMatches(iArr2[i], iArr)) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g(b bVar, Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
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
            if (next == 2 && depth2 <= depth && xmlPullParser.getName().equals("item")) {
                TypedArray obtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, tb2.i6) : theme.obtainStyledAttributes(attributeSet, tb2.i6, 0, 0);
                jp2 m = jp2.b(context, obtainAttributes.getResourceId(tb2.j6, 0), obtainAttributes.getResourceId(tb2.k6, 0)).m();
                obtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i = 0;
                for (int i2 = 0; i2 < attributeCount; i2++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i2);
                    if (attributeNameResource != m92.n0 && attributeNameResource != m92.o0) {
                        int i3 = i + 1;
                        if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i] = attributeNameResource;
                        i = i3;
                    }
                }
                bVar.i(StateSet.trimStateSet(iArr, i), m);
            }
        }
    }

    public static int h(int i) {
        int i2 = i & 5;
        return ((i & 10) >> 1) | (i2 << 1);
    }

    public jp2 c(boolean z) {
        if (!z || (this.e == null && this.f == null && this.g == null && this.h == null)) {
            return this.b;
        }
        jp2.b w = this.b.w();
        pt2 pt2Var = this.e;
        if (pt2Var != null) {
            w.F(pt2Var.e());
        }
        pt2 pt2Var2 = this.f;
        if (pt2Var2 != null) {
            w.J(pt2Var2.e());
        }
        pt2 pt2Var3 = this.g;
        if (pt2Var3 != null) {
            w.w(pt2Var3.e());
        }
        pt2 pt2Var4 = this.h;
        if (pt2Var4 != null) {
            w.A(pt2Var4.e());
        }
        return w.m();
    }

    protected jp2 d(int[] iArr) {
        int e = e(iArr);
        if (e < 0) {
            e = e(StateSet.WILD_CARD);
        }
        if (this.e == null && this.f == null && this.g == null && this.h == null) {
            return this.d[e];
        }
        jp2.b w = this.d[e].w();
        pt2 pt2Var = this.e;
        if (pt2Var != null) {
            w.F(pt2Var.d(iArr));
        }
        pt2 pt2Var2 = this.f;
        if (pt2Var2 != null) {
            w.J(pt2Var2.d(iArr));
        }
        pt2 pt2Var3 = this.g;
        if (pt2Var3 != null) {
            w.w(pt2Var3.d(iArr));
        }
        pt2 pt2Var4 = this.h;
        if (pt2Var4 != null) {
            w.A(pt2Var4.d(iArr));
        }
        return w.m();
    }

    public boolean f() {
        pt2 pt2Var;
        pt2 pt2Var2;
        pt2 pt2Var3;
        pt2 pt2Var4;
        return this.a > 1 || ((pt2Var = this.e) != null && pt2Var.h()) || (((pt2Var2 = this.f) != null && pt2Var2.h()) || (((pt2Var3 = this.g) != null && pt2Var3.h()) || ((pt2Var4 = this.h) != null && pt2Var4.h())));
    }

    public b i() {
        return new b(this);
    }

    private rt2(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.g = bVar.g;
        this.h = bVar.h;
    }
}
