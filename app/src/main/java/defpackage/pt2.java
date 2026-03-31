package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class pt2 {
    int a;
    private c90 b;
    int[][] c = new int[10][];
    c90[] d = new c90[10];

    private void a(int[] iArr, c90 c90Var) {
        int i = this.a;
        if (i == 0 || iArr.length == 0) {
            this.b = c90Var;
        }
        if (i >= this.c.length) {
            f(i, i + 10);
        }
        int[][] iArr2 = this.c;
        int i2 = this.a;
        iArr2[i2] = iArr;
        this.d[i2] = c90Var;
        this.a = i2 + 1;
    }

    public static pt2 b(c90 c90Var) {
        pt2 pt2Var = new pt2();
        pt2Var.a(StateSet.WILD_CARD, c90Var);
        return pt2Var;
    }

    public static pt2 c(Context context, TypedArray typedArray, int i, c90 c90Var) {
        int next;
        int resourceId = typedArray.getResourceId(i, 0);
        if (resourceId == 0) {
            return b(jp2.m(typedArray, i, c90Var));
        }
        if (!context.getResources().getResourceTypeName(resourceId).equals("xml")) {
            return b(jp2.m(typedArray, i, c90Var));
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(resourceId);
            try {
                pt2 pt2Var = new pt2();
                AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (xml.getName().equals("selector")) {
                    pt2Var.i(context, xml, asAttributeSet, context.getTheme());
                }
                xml.close();
                return pt2Var;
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
            return b(c90Var);
        }
    }

    private void f(int i, int i2) {
        int[][] iArr = new int[i2][];
        System.arraycopy(this.c, 0, iArr, 0, i);
        this.c = iArr;
        c90[] c90VarArr = new c90[i2];
        System.arraycopy(this.d, 0, c90VarArr, 0, i);
        this.d = c90VarArr;
    }

    private int g(int[] iArr) {
        int[][] iArr2 = this.c;
        for (int i = 0; i < this.a; i++) {
            if (StateSet.stateSetMatches(iArr2[i], iArr)) {
                return i;
            }
        }
        return -1;
    }

    private void i(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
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
                TypedArray obtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, tb2.o9) : theme.obtainStyledAttributes(attributeSet, tb2.o9, 0, 0);
                c90 m = jp2.m(obtainAttributes, tb2.u9, new c(0.0f));
                obtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i = 0;
                for (int i2 = 0; i2 < attributeCount; i2++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i2);
                    if (attributeNameResource != m92.r) {
                        int i3 = i + 1;
                        if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i] = attributeNameResource;
                        i = i3;
                    }
                }
                a(StateSet.trimStateSet(iArr, i), m);
            }
        }
    }

    public c90 d(int[] iArr) {
        int g = g(iArr);
        if (g < 0) {
            g = g(StateSet.WILD_CARD);
        }
        return g < 0 ? this.b : this.d[g];
    }

    public c90 e() {
        return this.b;
    }

    public boolean h() {
        return this.a > 1;
    }
}
