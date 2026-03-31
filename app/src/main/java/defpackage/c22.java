package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import net.metaquotes.metatrader4.tools.Settings;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class c22 {
    public static boolean a(Context context, String str) {
        return context.checkSelfPermission(str) == 0;
    }

    private static void b(String str) {
        if (str == null || d(str)) {
            return;
        }
        try {
            ArrayList arrayList = (ArrayList) Settings.f("Permissions.Known");
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(str);
            Settings.q("Permissions.Known", arrayList);
        } catch (ClassCastException unused) {
        }
    }

    public static boolean c(Activity activity, String[] strArr, int i) {
        if (activity == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            String str = strArr[i2];
            if (str != null && activity.checkSelfPermission(str) != 0) {
                arrayList.add(strArr[i2]);
                b(strArr[i2]);
            }
        }
        if (arrayList.size() == 0) {
            return true;
        }
        activity.requestPermissions((String[]) arrayList.toArray(new String[arrayList.size()]), i);
        return false;
    }

    private static boolean d(String str) {
        try {
            ArrayList arrayList = (ArrayList) Settings.f("Permissions.Known");
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (TextUtils.equals((CharSequence) arrayList.get(i), str)) {
                        return true;
                    }
                }
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }
}
