package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.util.Log;
import android.util.Xml;
import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.g03;
import defpackage.o41;
import defpackage.q41;
import defpackage.s41;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class d {
    static HashMap b;
    private HashMap a = new HashMap();

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        try {
            hashMap.put("KeyAttribute", a.class.getConstructor(null));
            b.put("KeyPosition", q41.class.getConstructor(null));
            b.put("KeyCycle", o41.class.getConstructor(null));
            b.put("KeyTimeCycle", e.class.getConstructor(null));
            b.put("KeyTrigger", s41.class.getConstructor(null));
        } catch (NoSuchMethodException e) {
            Log.e("KeyFrames", "unable to load", e);
        }
    }

    public d(Context context, XmlPullParser xmlPullParser) {
        try {
            int eventType = xmlPullParser.getEventType();
            while (eventType != 1) {
                if (eventType == 2) {
                    String name = xmlPullParser.getName();
                    if (b.containsKey(name)) {
                        try {
                            g03.a(((Constructor) b.get(name)).newInstance(null));
                            Xml.asAttributeSet(xmlPullParser);
                            throw null;
                        } catch (Exception e) {
                            Log.e("KeyFrames", "unable to create ", e);
                        }
                    } else {
                        name.equalsIgnoreCase("CustomAttribute");
                    }
                } else if (eventType == 3 && "KeyFrameSet".equals(xmlPullParser.getName())) {
                    return;
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        } catch (XmlPullParserException e3) {
            e3.printStackTrace();
        }
    }

    public void a(g gVar) {
        ArrayList arrayList = (ArrayList) this.a.get(Integer.valueOf(gVar.b));
        if (arrayList != null) {
            gVar.a(arrayList);
        }
        ArrayList arrayList2 = (ArrayList) this.a.get(-1);
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            if (it.hasNext()) {
                g03.a(it.next());
                String str = ((ConstraintLayout.LayoutParams) gVar.a.getLayoutParams()).V;
                throw null;
            }
        }
    }
}
