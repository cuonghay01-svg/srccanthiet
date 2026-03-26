/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.String
 */
package ru.levin.modules.render;

import ru.levin.events.Event;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;

@FunctionAnnotation(name="ViewModel", desc="\u0418\u0437\u043c\u0435\u043d\u0435\u043d\u0438\u0435 \u043f\u043e\u0437\u0438\u0446\u0438\u0438 \u0440\u0443\u043a", type=Type.Render)
public class ViewModel
extends Function {
    public final SliderSetting right_x = new SliderSetting("RightX", 0.6000000238418579, -2.0, 2.0, 0.10000000149011612);
    public final SliderSetting right_y = new SliderSetting("RightY", -0.6000000238418579, -2.0, 2.0, 0.10000000149011612);
    public final SliderSetting right_z = new SliderSetting("RightZ", -0.800000011920929, -2.0, 2.0, 0.10000000149011612);
    public final SliderSetting left_x = new SliderSetting("LeftX", 0.0, -2.0, 2.0, 0.10000000149011612);
    public final SliderSetting left_y = new SliderSetting("LeftY", 0.0, -2.0, 2.0, 0.10000000149011612);
    public final SliderSetting left_z = new SliderSetting("LeftZ", 0.0, -2.0, 2.0, 0.10000000149011612);

    public ViewModel() {
        this.addSettings(this.right_x, this.right_y, this.right_z, this.left_x, this.left_y, this.left_z);
    }

    @Override
    public void onEvent(Event event) {
    }
}

