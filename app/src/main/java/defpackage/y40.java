package defpackage;

import android.text.TextUtils;
import android.util.JsonReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class y40 {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    private final List b(JsonReader jsonReader) {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            String nextString = jsonReader.nextString();
            if (nextString != null && !yi2.O(nextString)) {
                arrayList.add(nextString);
            }
        }
        jsonReader.endArray();
        return arrayList;
    }

    private final x40 c(JsonReader jsonReader) {
        jsonReader.beginObject();
        String str = "";
        String str2 = "";
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            if (TextUtils.equals(nextName, "country")) {
                str = jsonReader.nextString();
                v11.d(str, "nextString(...)");
            } else if (TextUtils.equals(nextName, "city")) {
                str2 = jsonReader.nextString();
                v11.d(str2, "nextString(...)");
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return new x40(str, str2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final w40 a(String str) {
        if (str == null) {
            return null;
        }
        List h = j10.h();
        JsonReader jsonReader = new JsonReader(new StringReader(str));
        try {
            try {
                jsonReader.beginObject();
                String str2 = null;
                String str3 = null;
                x40 x40Var = null;
                String str4 = null;
                List list = h;
                while (jsonReader.hasNext()) {
                    String nextName = jsonReader.nextName();
                    if (nextName != null) {
                        switch (nextName.hashCode()) {
                            case -905826493:
                                if (!nextName.equals("server")) {
                                    break;
                                } else {
                                    list = b(jsonReader);
                                    break;
                                }
                            case -64687999:
                                if (!nextName.equals("utm_campaign")) {
                                    break;
                                } else {
                                    str2 = jsonReader.nextString();
                                    break;
                                }
                            case 102225:
                                if (!nextName.equals("geo")) {
                                    break;
                                } else {
                                    x40Var = c(jsonReader);
                                    break;
                                }
                            case 1612915221:
                                if (!nextName.equals("utm_cookie")) {
                                    break;
                                } else {
                                    str4 = jsonReader.nextString();
                                    break;
                                }
                            case 1984149904:
                                if (!nextName.equals("servers")) {
                                    break;
                                } else {
                                    list = b(jsonReader);
                                    break;
                                }
                            case 2071166924:
                                if (!nextName.equals("utm_source")) {
                                    break;
                                } else {
                                    str3 = jsonReader.nextString();
                                    break;
                                }
                        }
                    }
                    jsonReader.skipValue();
                }
                jsonReader.endObject();
                qu2 qu2Var = qu2.a;
                v00.a(jsonReader, null);
                return new w40(str2, str3, list, x40Var, str4);
            } finally {
            }
        } catch (IOException unused) {
            v00.a(jsonReader, null);
            return null;
        }
    }
}
