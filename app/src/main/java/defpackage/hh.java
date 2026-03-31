package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.metaquotes.metatrader4.network.BrokerInfo;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class hh {
    private final JSONArray a(String str) {
        if (vu2.W(str)) {
            return null;
        }
        try {
            return new JSONObject(str).optJSONArray("result");
        } catch (JSONException unused) {
            return null;
        }
    }

    private final BrokerInfo b(JSONObject jSONObject) {
        BrokerInfo brokerInfo;
        String optString = jSONObject.optString("company");
        String optString2 = jSONObject.optString("website");
        String optString3 = jSONObject.optString("genericEmail");
        String optString4 = jSONObject.optString("registrationAddress");
        String optString5 = jSONObject.optString("officesLocation");
        String optString6 = jSONObject.optString("abuseEmail");
        String optString7 = jSONObject.optString("abuseUrl");
        String optString8 = jSONObject.optString("phone");
        String optString9 = jSONObject.optString("registrationNumber");
        boolean optBoolean = jSONObject.optBoolean("regulation");
        String optString10 = jSONObject.optString("regulationStatus");
        String optString11 = jSONObject.optString("legalCountry");
        boolean optBoolean2 = jSONObject.optBoolean("limitedAccess");
        String optString12 = jSONObject.optString("logoHash");
        List g = g(jSONObject.optJSONArray("servers"));
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("redirect");
            k61.b(jSONObject2);
            brokerInfo = b(jSONObject2);
        } catch (Exception unused) {
            brokerInfo = null;
        }
        return new BrokerInfo(optString9, optString, optString4, optString5, optString2, optString3, optString6, optString8, optString7, optBoolean, optString10, optString11, optBoolean2, optString12, g, brokerInfo);
    }

    private final List d(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String optString = jSONArray.optString(i);
                k61.b(optString);
                if (optString.length() > 0) {
                    arrayList.add(optString);
                }
            }
        }
        return arrayList;
    }

    private final gx0 e(Map map) {
        try {
            List list = (List) map.get("X-Geo");
            if (list != null && !list.isEmpty()) {
                List m0 = vu2.m0((String) list.get(0), new String[]{";"}, false, 0, 6, null);
                if (m0.size() < 4) {
                    return null;
                }
                String str = (String) m0.get(0);
                String str2 = (String) m0.get(1);
                String str3 = (String) m0.get(2);
                List m02 = vu2.m0((CharSequence) m0.get(3), new String[]{":"}, false, 0, 6, null);
                if (m02.size() < 2) {
                    return null;
                }
                return new gx0(str, str2, str3, (String) m02.get(1), (String) m02.get(0));
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private final List g(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                qh f = f(jSONArray.optJSONObject(i));
                if (f != null) {
                    arrayList.add(f);
                }
            }
        }
        return arrayList;
    }

    public final sh c(Map map, String str) {
        JSONArray a;
        k61.e(map, "headers");
        if (str == null || (a = a(str)) == null || a.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            int length = a.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = a.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(b(optJSONObject));
                }
            }
            sh shVar = new sh();
            shVar.a = arrayList;
            shVar.b = e(map);
            return shVar;
        } catch (JSONException unused) {
            return null;
        }
    }

    public final qh f(JSONObject jSONObject) {
        int i;
        qh qhVar = null;
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("name");
        List d = d(jSONObject.optJSONArray("access"));
        int optInt = jSONObject.optInt("isDemo");
        String optString2 = jSONObject.optString("leverage");
        String optString3 = jSONObject.optString("group");
        boolean optBoolean = jSONObject.optBoolean("limitedAccess");
        try {
            String optString4 = jSONObject.optString("deposit");
            k61.d(optString4, "optString(...)");
            i = Integer.parseInt(optString4);
        } catch (Exception unused) {
            i = 0;
        }
        int i2 = i;
        try {
            qhVar = f(jSONObject.getJSONObject("redirect"));
        } catch (Exception unused2) {
        }
        return new qh(optString, d, optInt, optString2, optString3, i2, optBoolean, qhVar);
    }
}
