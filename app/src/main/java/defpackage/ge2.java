package defpackage;

import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class ge2 {
    public static CharSequence a(Resources resources, int i, boolean z) {
        return b(resources, resources.getString(i), z);
    }

    public static CharSequence b(Resources resources, String str, boolean z) {
        if (!z) {
            return str;
        }
        int length = str.length();
        SpannableString spannableString = new SpannableString(str + " *");
        spannableString.setSpan(new ForegroundColorSpan(resources.getColor(t92.A)), length + 1, length + 2, 0);
        return spannableString;
    }
}
