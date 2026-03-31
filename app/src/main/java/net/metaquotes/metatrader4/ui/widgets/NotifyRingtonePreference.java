package net.metaquotes.metatrader4.ui.widgets;

import android.content.Context;
import android.net.Uri;
import android.preference.RingtonePreference;
import android.util.AttributeSet;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class NotifyRingtonePreference extends RingtonePreference {
    private Uri m;

    public NotifyRingtonePreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.preference.RingtonePreference
    protected Uri onRestoreRingtone() {
        return this.m;
    }

    public NotifyRingtonePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
