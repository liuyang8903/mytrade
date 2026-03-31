package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import defpackage.rr1;
import defpackage.uq1;
import defpackage.zo1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class qr1 {
    public static final a c = new a(null);
    private static final ThreadLocal d = new ThreadLocal();
    private final Context a;
    private final ts1 b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        public final ur1 a(TypedValue typedValue, ur1 ur1Var, ur1 ur1Var2, String str, String str2) {
            k61.e(typedValue, "value");
            k61.e(ur1Var2, "expectedNavType");
            k61.e(str2, "foundType");
            if (ur1Var == null || ur1Var == ur1Var2) {
                return ur1Var == null ? ur1Var2 : ur1Var;
            }
            throw new XmlPullParserException("Type is " + str + " but found " + str2 + ": " + typedValue.data);
        }

        private a() {
        }
    }

    public qr1(Context context, ts1 ts1Var) {
        k61.e(context, "context");
        k61.e(ts1Var, "navigatorProvider");
        this.a = context;
        this.b = ts1Var;
    }

    private final ar1 a(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, int i) {
        int depth;
        ts1 ts1Var = this.b;
        String name = xmlResourceParser.getName();
        k61.d(name, "getName(...)");
        ar1 c2 = ts1Var.d(name).c();
        c2.C(this.a, attributeSet);
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2) {
                String name2 = xmlResourceParser.getName();
                if (k61.a("argument", name2)) {
                    f(resources, c2, attributeSet, i);
                } else if (k61.a("deepLink", name2)) {
                    g(resources, c2, attributeSet);
                } else if (k61.a("action", name2)) {
                    c(resources, c2, attributeSet, xmlResourceParser, i);
                } else {
                    Resources resources2 = resources;
                    XmlResourceParser xmlResourceParser2 = xmlResourceParser;
                    AttributeSet attributeSet2 = attributeSet;
                    int i2 = i;
                    if (k61.a("include", name2) && (c2 instanceof hr1)) {
                        TypedArray obtainAttributes = resources2.obtainAttributes(attributeSet2, dc2.i);
                        k61.d(obtainAttributes, "obtainAttributes(...)");
                        ((hr1) c2).L(b(obtainAttributes.getResourceId(dc2.j, 0)));
                        b83 b83Var = b83.a;
                        obtainAttributes.recycle();
                    } else if (c2 instanceof hr1) {
                        ((hr1) c2).L(a(resources2, xmlResourceParser2, attributeSet2, i2));
                    }
                    resources = resources2;
                    attributeSet = attributeSet2;
                    xmlResourceParser = xmlResourceParser2;
                    i = i2;
                }
            }
        }
        return c2;
    }

    private final void c(Resources resources, ar1 ar1Var, AttributeSet attributeSet, XmlResourceParser xmlResourceParser, int i) {
        i12[] i12VarArr;
        int depth;
        Context context = this.a;
        int[] iArr = ec2.a;
        k61.d(iArr, "NavAction");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        int resourceId = obtainStyledAttributes.getResourceId(ec2.b, 0);
        yo1 yo1Var = new yo1(obtainStyledAttributes.getResourceId(ec2.c, 0), null, null, 6, null);
        rr1.a aVar = new rr1.a();
        aVar.d(obtainStyledAttributes.getBoolean(ec2.f, false));
        aVar.m(obtainStyledAttributes.getBoolean(ec2.l, false));
        aVar.h(obtainStyledAttributes.getResourceId(ec2.i, -1), obtainStyledAttributes.getBoolean(ec2.j, false), obtainStyledAttributes.getBoolean(ec2.k, false));
        aVar.b(obtainStyledAttributes.getResourceId(ec2.d, -1));
        aVar.c(obtainStyledAttributes.getResourceId(ec2.e, -1));
        aVar.e(obtainStyledAttributes.getResourceId(ec2.g, -1));
        aVar.f(obtainStyledAttributes.getResourceId(ec2.h, -1));
        yo1Var.e(aVar.a());
        Map h = lh1.h();
        if (h.isEmpty()) {
            i12VarArr = new i12[0];
        } else {
            ArrayList arrayList = new ArrayList(h.size());
            for (Map.Entry entry : h.entrySet()) {
                arrayList.add(f53.a((String) entry.getKey(), entry.getValue()));
            }
            i12VarArr = (i12[]) arrayList.toArray(new i12[0]);
        }
        Bundle a2 = hi.a((i12[]) Arrays.copyOf(i12VarArr, i12VarArr.length));
        mj2.a(a2);
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && k61.a("argument", xmlResourceParser.getName())) {
                e(resources, a2, attributeSet, i);
            }
        }
        if (!bj2.v(bj2.a(a2))) {
            yo1Var.d(a2);
        }
        ar1Var.D(resourceId, yo1Var);
        obtainStyledAttributes.recycle();
    }

    private final zo1 d(TypedArray typedArray, Resources resources, int i) {
        int valueOf;
        zo1.a aVar = new zo1.a();
        aVar.c(typedArray.getBoolean(ec2.q, false));
        ThreadLocal threadLocal = d;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        TypedValue typedValue2 = typedValue;
        String string = typedArray.getString(ec2.p);
        Object obj = null;
        ur1 a2 = string != null ? ur1.c.a(string, resources.getResourcePackageName(i)) : null;
        int i2 = ec2.o;
        if (typedArray.getValue(i2, typedValue2)) {
            ur1 ur1Var = ur1.e;
            if (a2 == ur1Var) {
                int i3 = typedValue2.resourceId;
                if (i3 != 0) {
                    valueOf = Integer.valueOf(i3);
                } else {
                    if (typedValue2.type != 16 || typedValue2.data != 0) {
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue2.string) + "' for " + a2.b() + ". Must be a reference to a resource.");
                    }
                    valueOf = 0;
                }
            } else {
                int i4 = typedValue2.resourceId;
                if (i4 != 0) {
                    if (a2 != null) {
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue2.string) + "' for " + a2.b() + ". You must use a \"" + ur1Var.b() + "\" type to reference other resources.");
                    }
                    valueOf = Integer.valueOf(i4);
                    a2 = ur1Var;
                } else if (a2 == ur1.q) {
                    obj = typedArray.getString(i2);
                } else {
                    int i5 = typedValue2.type;
                    if (i5 == 3) {
                        String obj2 = typedValue2.string.toString();
                        if (a2 == null) {
                            a2 = ur1.c.b(obj2);
                        }
                        obj = a2.l(obj2);
                    } else if (i5 == 4) {
                        a2 = c.a(typedValue2, a2, ur1.k, string, "float");
                        obj = Float.valueOf(typedValue2.getFloat());
                    } else if (i5 == 5) {
                        a2 = c.a(typedValue2, a2, ur1.d, string, "dimension");
                        obj = Integer.valueOf((int) typedValue2.getDimension(resources.getDisplayMetrics()));
                    } else if (i5 == 18) {
                        a2 = c.a(typedValue2, a2, ur1.n, string, "boolean");
                        obj = Boolean.valueOf(typedValue2.data != 0);
                    } else {
                        if (i5 < 16 || i5 > 31) {
                            throw new XmlPullParserException("unsupported argument type " + typedValue2.type);
                        }
                        ur1 ur1Var2 = ur1.k;
                        if (a2 == ur1Var2) {
                            a2 = c.a(typedValue2, a2, ur1Var2, string, "float");
                            obj = Float.valueOf(typedValue2.data);
                        } else {
                            a2 = c.a(typedValue2, a2, ur1.d, string, "integer");
                            obj = Integer.valueOf(typedValue2.data);
                        }
                    }
                }
            }
            obj = valueOf;
        }
        if (obj != null) {
            aVar.b(obj);
        }
        if (a2 != null) {
            aVar.d(a2);
        }
        return aVar.a();
    }

    private final void e(Resources resources, Bundle bundle, AttributeSet attributeSet, int i) {
        TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, ec2.m);
        k61.d(obtainAttributes, "obtainAttributes(...)");
        String string = obtainAttributes.getString(ec2.n);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        zo1 d2 = d(obtainAttributes, resources, i);
        if (d2.b()) {
            d2.e(string, bundle);
        }
        b83 b83Var = b83.a;
        obtainAttributes.recycle();
    }

    private final void f(Resources resources, ar1 ar1Var, AttributeSet attributeSet, int i) {
        TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, ec2.m);
        k61.d(obtainAttributes, "obtainAttributes(...)");
        String string = obtainAttributes.getString(ec2.n);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        ar1Var.a(string, d(obtainAttributes, resources, i));
        b83 b83Var = b83.a;
        obtainAttributes.recycle();
    }

    private final void g(Resources resources, ar1 ar1Var, AttributeSet attributeSet) {
        TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, ec2.r);
        k61.d(obtainAttributes, "obtainAttributes(...)");
        String string = obtainAttributes.getString(ec2.u);
        String string2 = obtainAttributes.getString(ec2.s);
        String string3 = obtainAttributes.getString(ec2.t);
        if ((string == null || string.length() == 0) && ((string2 == null || string2.length() == 0) && (string3 == null || string3.length() == 0))) {
            throw new XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
        }
        uq1.a aVar = new uq1.a();
        if (string != null) {
            String packageName = this.a.getPackageName();
            k61.d(packageName, "getPackageName(...)");
            aVar.d(vu2.D(string, "${applicationId}", packageName, false, 4, null));
        }
        if (string2 != null && string2.length() != 0) {
            String packageName2 = this.a.getPackageName();
            k61.d(packageName2, "getPackageName(...)");
            aVar.b(vu2.D(string2, "${applicationId}", packageName2, false, 4, null));
        }
        if (string3 != null) {
            String packageName3 = this.a.getPackageName();
            k61.d(packageName3, "getPackageName(...)");
            aVar.c(vu2.D(string3, "${applicationId}", packageName3, false, 4, null));
        }
        ar1Var.f(aVar.a());
        b83 b83Var = b83.a;
        obtainAttributes.recycle();
    }

    public final hr1 b(int i) {
        int next;
        Resources resources = this.a.getResources();
        XmlResourceParser xml = resources.getXml(i);
        k61.d(xml, "getXml(...)");
        AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
        do {
            try {
                try {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } catch (Exception e) {
                    throw new RuntimeException("Exception inflating " + resources.getResourceName(i) + " line " + xml.getLineNumber(), e);
                }
            } finally {
                xml.close();
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        k61.b(resources);
        k61.b(asAttributeSet);
        ar1 a2 = a(resources, xml, asAttributeSet, i);
        if (a2 instanceof hr1) {
            return (hr1) a2;
        }
        throw new IllegalArgumentException(("Root element <" + name + "> did not inflate into a NavGraph").toString());
    }
}
