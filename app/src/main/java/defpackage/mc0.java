package defpackage;

import android.net.UrlQuerySanitizer;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class mc0 {
    private final boolean a(String str, String... strArr) {
        for (String str2 : strArr) {
            if (vu2.x(str2, str, true)) {
                return true;
            }
        }
        return false;
    }

    public final lc0 b(String str) {
        List j;
        UrlQuerySanitizer urlQuerySanitizer = new UrlQuerySanitizer();
        urlQuerySanitizer.setAllowUnregisteredParamaters(true);
        urlQuerySanitizer.parseQuery(str);
        List<UrlQuerySanitizer.ParameterValuePair> parameterList = urlQuerySanitizer.getParameterList();
        String str2 = null;
        if (parameterList == null || parameterList.isEmpty()) {
            return new lc0(null, null, j20.j());
        }
        ArrayList arrayList = new ArrayList();
        String str3 = null;
        for (UrlQuerySanitizer.ParameterValuePair parameterValuePair : parameterList) {
            String str4 = parameterValuePair.mParameter;
            k61.d(str4, "mParameter");
            if (a(str4, "utm_campaign")) {
                str2 = parameterValuePair.mValue;
            }
            String str5 = parameterValuePair.mParameter;
            k61.d(str5, "mParameter");
            if (a(str5, "utm_source")) {
                str3 = parameterValuePair.mValue;
            }
            String str6 = parameterValuePair.mParameter;
            k61.d(str6, "mParameter");
            if (a(str6, "servers", "server")) {
                String str7 = parameterValuePair.mValue;
                k61.d(str7, "mValue");
                List m0 = vu2.m0(str7, new String[]{","}, false, 0, 6, null);
                if (!m0.isEmpty()) {
                    ListIterator listIterator = m0.listIterator(m0.size());
                    while (listIterator.hasPrevious()) {
                        if (((String) listIterator.previous()).length() != 0) {
                            j = j20.p0(m0, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                }
                j = j20.j();
                arrayList.addAll(j);
            }
        }
        return new lc0(str2, str3, arrayList);
    }
}
