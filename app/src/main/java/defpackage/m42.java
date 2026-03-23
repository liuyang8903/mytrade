package defpackage;

import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class m42 {
    public static CharSequence a(Resources resources, int i, boolean z) {
        return b(resources, resources.getString(i), z);
    }

    public static CharSequence b(Resources resources, String str, boolean z) {
        if (!z) {
            return str;
        }
        int length = str.length();
        SpannableString spannableString = new SpannableString(str + " *");
        spannableString.setSpan(new ForegroundColorSpan(resources.getColor(j02.B)), length + 1, length + 2, 0);
        return spannableString;
    }
}
