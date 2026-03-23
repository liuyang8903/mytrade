package defpackage;

import android.net.UrlQuerySanitizer;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class oa0 {
    private final boolean a(String str, String... strArr) {
        for (String str2 : strArr) {
            if (yi2.r(str2, str, true)) {
                return true;
            }
        }
        return false;
    }

    public final na0 b(String str) {
        List h;
        UrlQuerySanitizer urlQuerySanitizer = new UrlQuerySanitizer();
        urlQuerySanitizer.setAllowUnregisteredParamaters(true);
        urlQuerySanitizer.parseQuery(str);
        List<UrlQuerySanitizer.ParameterValuePair> parameterList = urlQuerySanitizer.getParameterList();
        String str2 = null;
        if (parameterList == null || parameterList.isEmpty()) {
            return new na0(null, null, j10.h());
        }
        ArrayList arrayList = new ArrayList();
        String str3 = null;
        for (UrlQuerySanitizer.ParameterValuePair parameterValuePair : parameterList) {
            String str4 = parameterValuePair.mParameter;
            v11.d(str4, "mParameter");
            if (a(str4, "utm_campaign")) {
                str2 = parameterValuePair.mValue;
            }
            String str5 = parameterValuePair.mParameter;
            v11.d(str5, "mParameter");
            if (a(str5, "utm_source")) {
                str3 = parameterValuePair.mValue;
            }
            String str6 = parameterValuePair.mParameter;
            v11.d(str6, "mParameter");
            if (a(str6, "servers", "server")) {
                String str7 = parameterValuePair.mValue;
                v11.d(str7, "mValue");
                List a0 = yi2.a0(str7, new String[]{","}, false, 0, 6, null);
                if (!a0.isEmpty()) {
                    ListIterator listIterator = a0.listIterator(a0.size());
                    while (listIterator.hasPrevious()) {
                        if (((String) listIterator.previous()).length() != 0) {
                            h = j10.i0(a0, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                }
                h = j10.h();
                arrayList.addAll(h);
            }
        }
        return new na0(str2, str3, arrayList);
    }
}
