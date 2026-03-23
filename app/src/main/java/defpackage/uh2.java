package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class uh2 {
    int a = -1;
    int b = -1;
    int c = -1;
    private SparseArray d = new SparseArray();
    private SparseArray e = new SparseArray();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class a {
        int a;
        ArrayList b = new ArrayList();
        int c;
        boolean d;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.c = -1;
            this.d = false;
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
                        this.d = true;
                    }
                }
            }
            obtainStyledAttributes.recycle();
        }

        void a(b bVar) {
            this.b.add(bVar);
        }

        public int b(float f, float f2) {
            for (int i = 0; i < this.b.size(); i++) {
                if (((b) this.b.get(i)).a(f, f2)) {
                    return i;
                }
            }
            return -1;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class b {
        float a;
        float b;
        float c;
        float d;
        int e;
        boolean f;

        public b(Context context, XmlPullParser xmlPullParser) {
            this.a = Float.NaN;
            this.b = Float.NaN;
            this.c = Float.NaN;
            this.d = Float.NaN;
            this.e = -1;
            this.f = false;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), o22.C6);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == o22.D6) {
                    this.e = obtainStyledAttributes.getResourceId(index, this.e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.e);
                    context.getResources().getResourceName(this.e);
                    if ("layout".equals(resourceTypeName)) {
                        this.f = true;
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

    public uh2(Context context, XmlPullParser xmlPullParser) {
        b(context, xmlPullParser);
    }

    private void b(Context context, XmlPullParser xmlPullParser) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), o22.Z5);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = obtainStyledAttributes.getIndex(i);
            if (index == o22.a6) {
                this.a = obtainStyledAttributes.getResourceId(index, this.a);
            }
        }
        try {
            int eventType = xmlPullParser.getEventType();
            a aVar = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlPullParser.getName();
                } else if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                aVar = new a(context, xmlPullParser);
                                this.d.put(aVar.a, aVar);
                                break;
                            }
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                            break;
                        case 1301459538:
                            if (name.equals("LayoutDescription")) {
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
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b bVar = new b(context, xmlPullParser);
                                if (aVar != null) {
                                    aVar.a(bVar);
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
                } else if (eventType != 3) {
                    continue;
                } else if ("StateSet".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    public int a(int i, int i2, float f, float f2) {
        a aVar = (a) this.d.get(i2);
        if (aVar == null) {
            return i2;
        }
        int i3 = 0;
        if (f != -1.0f && f2 != -1.0f) {
            ArrayList arrayList = aVar.b;
            int size = arrayList.size();
            b bVar = null;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                b bVar2 = (b) obj;
                if (bVar2.a(f, f2)) {
                    if (i != bVar2.e) {
                        bVar = bVar2;
                    }
                }
            }
            return bVar != null ? bVar.e : aVar.c;
        }
        if (aVar.c != i) {
            ArrayList arrayList2 = aVar.b;
            int size2 = arrayList2.size();
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                if (i == ((b) obj2).e) {
                }
            }
            return aVar.c;
        }
        return i;
    }

    public int c(int i, int i2, int i3) {
        return d(-1, i, i2, i3);
    }

    public int d(int i, int i2, float f, float f2) {
        int b2;
        if (i == i2) {
            a aVar = i2 == -1 ? (a) this.d.valueAt(0) : (a) this.d.get(this.b);
            if (aVar == null) {
                return -1;
            }
            return ((this.c == -1 || !((b) aVar.b.get(i)).a(f, f2)) && i != (b2 = aVar.b(f, f2))) ? b2 == -1 ? aVar.c : ((b) aVar.b.get(b2)).e : i;
        }
        a aVar2 = (a) this.d.get(i2);
        if (aVar2 == null) {
            return -1;
        }
        int b3 = aVar2.b(f, f2);
        return b3 == -1 ? aVar2.c : ((b) aVar2.b.get(b3)).e;
    }
}
