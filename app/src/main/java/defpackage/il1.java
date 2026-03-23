package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import defpackage.jl1;
import defpackage.mk1;
import defpackage.ri1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class il1 {
    public static final a c = new a(null);
    private static final ThreadLocal d = new ThreadLocal();
    private final Context a;
    private final hm1 b;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        public final ml1 a(TypedValue typedValue, ml1 ml1Var, ml1 ml1Var2, String str, String str2) {
            v11.e(typedValue, "value");
            v11.e(ml1Var2, "expectedNavType");
            v11.e(str2, "foundType");
            if (ml1Var == null || ml1Var == ml1Var2) {
                return ml1Var == null ? ml1Var2 : ml1Var;
            }
            throw new XmlPullParserException("Type is " + str + " but found " + str2 + ": " + typedValue.data);
        }

        private a() {
        }
    }

    public il1(Context context, hm1 hm1Var) {
        v11.e(context, "context");
        v11.e(hm1Var, "navigatorProvider");
        this.a = context;
        this.b = hm1Var;
    }

    private final sk1 a(Resources resources, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, int i) {
        int depth;
        hm1 hm1Var = this.b;
        String name = xmlResourceParser.getName();
        v11.d(name, "getName(...)");
        sk1 c2 = hm1Var.d(name).c();
        c2.B(this.a, attributeSet);
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2) {
                String name2 = xmlResourceParser.getName();
                if (v11.a("argument", name2)) {
                    f(resources, c2, attributeSet, i);
                } else if (v11.a("deepLink", name2)) {
                    g(resources, c2, attributeSet);
                } else if (v11.a("action", name2)) {
                    c(resources, c2, attributeSet, xmlResourceParser, i);
                } else {
                    Resources resources2 = resources;
                    XmlResourceParser xmlResourceParser2 = xmlResourceParser;
                    AttributeSet attributeSet2 = attributeSet;
                    int i2 = i;
                    if (v11.a("include", name2) && (c2 instanceof zk1)) {
                        TypedArray obtainAttributes = resources2.obtainAttributes(attributeSet2, t22.i);
                        v11.d(obtainAttributes, "obtainAttributes(...)");
                        ((zk1) c2).J(b(obtainAttributes.getResourceId(t22.j, 0)));
                        qu2 qu2Var = qu2.a;
                        obtainAttributes.recycle();
                    } else if (c2 instanceof zk1) {
                        ((zk1) c2).J(a(resources2, xmlResourceParser2, attributeSet2, i2));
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

    private final void c(Resources resources, sk1 sk1Var, AttributeSet attributeSet, XmlResourceParser xmlResourceParser, int i) {
        it1[] it1VarArr;
        int depth;
        Context context = this.a;
        int[] iArr = u22.a;
        v11.d(iArr, "NavAction");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        int resourceId = obtainStyledAttributes.getResourceId(u22.b, 0);
        qi1 qi1Var = new qi1(obtainStyledAttributes.getResourceId(u22.c, 0), null, null, 6, null);
        jl1.a aVar = new jl1.a();
        aVar.d(obtainStyledAttributes.getBoolean(u22.f, false));
        aVar.m(obtainStyledAttributes.getBoolean(u22.l, false));
        aVar.h(obtainStyledAttributes.getResourceId(u22.i, -1), obtainStyledAttributes.getBoolean(u22.j, false), obtainStyledAttributes.getBoolean(u22.k, false));
        aVar.b(obtainStyledAttributes.getResourceId(u22.d, -1));
        aVar.c(obtainStyledAttributes.getResourceId(u22.e, -1));
        aVar.e(obtainStyledAttributes.getResourceId(u22.g, -1));
        aVar.f(obtainStyledAttributes.getResourceId(u22.h, -1));
        qi1Var.e(aVar.a());
        Map h = dc1.h();
        if (h.isEmpty()) {
            it1VarArr = new it1[0];
        } else {
            ArrayList arrayList = new ArrayList(h.size());
            for (Map.Entry entry : h.entrySet()) {
                arrayList.add(ms2.a((String) entry.getKey(), entry.getValue()));
            }
            it1VarArr = (it1[]) arrayList.toArray(new it1[0]);
        }
        Bundle a2 = th.a((it1[]) Arrays.copyOf(it1VarArr, it1VarArr.length));
        w82.a(a2);
        int depth2 = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1 || ((depth = xmlResourceParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && v11.a("argument", xmlResourceParser.getName())) {
                e(resources, a2, attributeSet, i);
            }
        }
        if (!l82.v(l82.a(a2))) {
            qi1Var.d(a2);
        }
        sk1Var.C(resourceId, qi1Var);
        obtainStyledAttributes.recycle();
    }

    private final ri1 d(TypedArray typedArray, Resources resources, int i) {
        int valueOf;
        ri1.a aVar = new ri1.a();
        aVar.c(typedArray.getBoolean(u22.q, false));
        ThreadLocal threadLocal = d;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        TypedValue typedValue2 = typedValue;
        String string = typedArray.getString(u22.p);
        Object obj = null;
        ml1 a2 = string != null ? ml1.c.a(string, resources.getResourcePackageName(i)) : null;
        int i2 = u22.o;
        if (typedArray.getValue(i2, typedValue2)) {
            ml1 ml1Var = ml1.e;
            if (a2 == ml1Var) {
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
                        throw new XmlPullParserException("unsupported value '" + ((Object) typedValue2.string) + "' for " + a2.b() + ". You must use a \"" + ml1Var.b() + "\" type to reference other resources.");
                    }
                    valueOf = Integer.valueOf(i4);
                    a2 = ml1Var;
                } else if (a2 == ml1.q) {
                    obj = typedArray.getString(i2);
                } else {
                    int i5 = typedValue2.type;
                    if (i5 == 3) {
                        String obj2 = typedValue2.string.toString();
                        if (a2 == null) {
                            a2 = ml1.c.b(obj2);
                        }
                        obj = a2.l(obj2);
                    } else if (i5 == 4) {
                        a2 = c.a(typedValue2, a2, ml1.k, string, "float");
                        obj = Float.valueOf(typedValue2.getFloat());
                    } else if (i5 == 5) {
                        a2 = c.a(typedValue2, a2, ml1.d, string, "dimension");
                        obj = Integer.valueOf((int) typedValue2.getDimension(resources.getDisplayMetrics()));
                    } else if (i5 == 18) {
                        a2 = c.a(typedValue2, a2, ml1.n, string, "boolean");
                        obj = Boolean.valueOf(typedValue2.data != 0);
                    } else {
                        if (i5 < 16 || i5 > 31) {
                            throw new XmlPullParserException("unsupported argument type " + typedValue2.type);
                        }
                        ml1 ml1Var2 = ml1.k;
                        if (a2 == ml1Var2) {
                            a2 = c.a(typedValue2, a2, ml1Var2, string, "float");
                            obj = Float.valueOf(typedValue2.data);
                        } else {
                            a2 = c.a(typedValue2, a2, ml1.d, string, "integer");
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
        TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, u22.m);
        v11.d(obtainAttributes, "obtainAttributes(...)");
        String string = obtainAttributes.getString(u22.n);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        ri1 d2 = d(obtainAttributes, resources, i);
        if (d2.b()) {
            d2.e(string, bundle);
        }
        qu2 qu2Var = qu2.a;
        obtainAttributes.recycle();
    }

    private final void f(Resources resources, sk1 sk1Var, AttributeSet attributeSet, int i) {
        TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, u22.m);
        v11.d(obtainAttributes, "obtainAttributes(...)");
        String string = obtainAttributes.getString(u22.n);
        if (string == null) {
            throw new XmlPullParserException("Arguments must have a name");
        }
        sk1Var.f(string, d(obtainAttributes, resources, i));
        qu2 qu2Var = qu2.a;
        obtainAttributes.recycle();
    }

    private final void g(Resources resources, sk1 sk1Var, AttributeSet attributeSet) {
        TypedArray obtainAttributes = resources.obtainAttributes(attributeSet, u22.r);
        v11.d(obtainAttributes, "obtainAttributes(...)");
        String string = obtainAttributes.getString(u22.u);
        String string2 = obtainAttributes.getString(u22.s);
        String string3 = obtainAttributes.getString(u22.t);
        if ((string == null || string.length() == 0) && ((string2 == null || string2.length() == 0) && (string3 == null || string3.length() == 0))) {
            throw new XmlPullParserException("Every <deepLink> must include at least one of app:uri, app:action, or app:mimeType");
        }
        mk1.a aVar = new mk1.a();
        if (string != null) {
            String packageName = this.a.getPackageName();
            v11.d(packageName, "getPackageName(...)");
            aVar.d(yi2.x(string, "${applicationId}", packageName, false, 4, null));
        }
        if (string2 != null && string2.length() != 0) {
            String packageName2 = this.a.getPackageName();
            v11.d(packageName2, "getPackageName(...)");
            aVar.b(yi2.x(string2, "${applicationId}", packageName2, false, 4, null));
        }
        if (string3 != null) {
            String packageName3 = this.a.getPackageName();
            v11.d(packageName3, "getPackageName(...)");
            aVar.c(yi2.x(string3, "${applicationId}", packageName3, false, 4, null));
        }
        sk1Var.h(aVar.a());
        qu2 qu2Var = qu2.a;
        obtainAttributes.recycle();
    }

    public final zk1 b(int i) {
        int next;
        Resources resources = this.a.getResources();
        XmlResourceParser xml = resources.getXml(i);
        v11.d(xml, "getXml(...)");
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
        v11.b(resources);
        v11.b(asAttributeSet);
        sk1 a2 = a(resources, xml, asAttributeSet, i);
        if (a2 instanceof zk1) {
            return (zk1) a2;
        }
        throw new IllegalArgumentException(("Root element <" + name + "> did not inflate into a NavGraph").toString());
    }
}
