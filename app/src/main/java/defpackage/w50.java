package defpackage;

import android.text.TextUtils;
import android.util.JsonReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class w50 {
    public static final a a = new a(null);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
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
            if (nextString != null && !vu2.W(nextString)) {
                arrayList.add(nextString);
            }
        }
        jsonReader.endArray();
        return arrayList;
    }

    private final v50 c(JsonReader jsonReader) {
        jsonReader.beginObject();
        String str = "";
        String str2 = "";
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            if (TextUtils.equals(nextName, "country")) {
                str = jsonReader.nextString();
                k61.d(str, "nextString(...)");
            } else if (TextUtils.equals(nextName, "city")) {
                str2 = jsonReader.nextString();
                k61.d(str2, "nextString(...)");
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return new v50(str, str2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final u50 a(String str) {
        if (str == null) {
            return null;
        }
        List j = j20.j();
        JsonReader jsonReader = new JsonReader(new StringReader(str));
        try {
            try {
                jsonReader.beginObject();
                String str2 = null;
                String str3 = null;
                v50 v50Var = null;
                String str4 = null;
                List list = j;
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
                                    v50Var = c(jsonReader);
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
                b83 b83Var = b83.a;
                q10.a(jsonReader, null);
                return new u50(str2, str3, list, v50Var, str4);
            } finally {
            }
        } catch (IOException unused) {
            q10.a(jsonReader, null);
            return null;
        }
    }
}
