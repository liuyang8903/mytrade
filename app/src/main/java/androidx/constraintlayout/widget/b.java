package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import defpackage.o22;
import defpackage.r50;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class b {
    private final ConstraintLayout a;
    c b;
    int c = -1;
    int d = -1;
    private SparseArray e = new SparseArray();
    private SparseArray f = new SparseArray();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class a {
        int a;
        ArrayList b = new ArrayList();
        int c;
        c d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.c = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), o22.U5);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == o22.V5) {
                    this.a = obtainStyledAttributes.getResourceId(index, this.a);
                } else if (index == o22.W5) {
                    this.c = obtainStyledAttributes.getResourceId(index, this.c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.c);
                    context.getResources().getResourceName(this.c);
                    if ("layout".equals(resourceTypeName)) {
                        c cVar = new c();
                        this.d = cVar;
                        cVar.h(context, this.c);
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        void a(C0014b c0014b) {
            this.b.add(c0014b);
        }

        public int b(float f, float f2) {
            for (int i = 0; i < this.b.size(); i++) {
                if (((C0014b) this.b.get(i)).a(f, f2)) {
                    return i;
                }
            }
            return -1;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    /* renamed from: androidx.constraintlayout.widget.b$b, reason: collision with other inner class name */
    static class C0014b {
        float a;
        float b;
        float c;
        float d;
        int e;
        c f;

        public C0014b(Context context, XmlPullParser xmlPullParser) {
            this.a = Float.NaN;
            this.b = Float.NaN;
            this.c = Float.NaN;
            this.d = Float.NaN;
            this.e = -1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), o22.C6);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == o22.D6) {
                    this.e = obtainStyledAttributes.getResourceId(index, this.e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.e);
                    context.getResources().getResourceName(this.e);
                    if ("layout".equals(resourceTypeName)) {
                        c cVar = new c();
                        this.f = cVar;
                        cVar.h(context, this.e);
                    }
                } else if (index == o22.E6) {
                    this.d = obtainStyledAttributes.getDimension(index, this.d);
                } else if (index == o22.F6) {
                    this.b = obtainStyledAttributes.getDimension(index, this.b);
                } else if (index == o22.G6) {
                    this.c = obtainStyledAttributes.getDimension(index, this.c);
                } else if (index == o22.H6) {
                    this.a = obtainStyledAttributes.getDimension(index, this.a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            obtainStyledAttributes.recycle();
        }

        boolean a(float f, float f2) {
            if (!Float.isNaN(this.a) && f < this.a) {
                return false;
            }
            if (!Float.isNaN(this.b) && f2 < this.b) {
                return false;
            }
            if (Float.isNaN(this.c) || f <= this.c) {
                return Float.isNaN(this.d) || f2 <= this.d;
            }
            return false;
        }
    }

    b(Context context, ConstraintLayout constraintLayout, int i) {
        this.a = constraintLayout;
        a(context, i);
    }

    private void a(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            a aVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                b(context, xml);
                                break;
                            }
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                aVar = new a(context, xml);
                                this.e.put(aVar.a, aVar);
                                break;
                            }
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                break;
                            }
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                            break;
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                break;
                            }
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                C0014b c0014b = new C0014b(context, xml);
                                if (aVar != null) {
                                    aVar.a(c0014b);
                                    break;
                                } else {
                                    break;
                                }
                            }
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                            break;
                        default:
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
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

    private void b(Context context, XmlPullParser xmlPullParser) {
        c cVar = new c();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if ("id".equals(xmlPullParser.getAttributeName(i))) {
                String attributeValue = xmlPullParser.getAttributeValue(i);
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                cVar.w(context, xmlPullParser);
                this.f.put(identifier, cVar);
                return;
            }
        }
    }

    public void d(int i, float f, float f2) {
        int b;
        int i2 = this.c;
        if (i2 == i) {
            a aVar = i == -1 ? (a) this.e.valueAt(0) : (a) this.e.get(i2);
            int i3 = this.d;
            if ((i3 == -1 || !((C0014b) aVar.b.get(i3)).a(f, f2)) && this.d != (b = aVar.b(f, f2))) {
                c cVar = b == -1 ? this.b : ((C0014b) aVar.b.get(b)).f;
                if (b != -1) {
                    int i4 = ((C0014b) aVar.b.get(b)).e;
                }
                if (cVar == null) {
                    return;
                }
                this.d = b;
                cVar.d(this.a);
                return;
            }
            return;
        }
        this.c = i;
        a aVar2 = (a) this.e.get(i);
        int b2 = aVar2.b(f, f2);
        c cVar2 = b2 == -1 ? aVar2.d : ((C0014b) aVar2.b.get(b2)).f;
        if (b2 != -1) {
            int i5 = ((C0014b) aVar2.b.get(b2)).e;
        }
        if (cVar2 != null) {
            this.d = b2;
            cVar2.d(this.a);
            return;
        }
        Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i + ", dim =" + f + ", " + f2);
    }

    public void c(r50 r50Var) {
    }
}
