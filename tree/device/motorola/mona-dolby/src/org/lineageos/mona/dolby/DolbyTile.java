/*
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.mona.dolby;

import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;

public class DolbyTile extends TileService {
    @Override
    public void onStartListening() {
        update();
    }

    @Override
    public void onClick() {
        DolbyController dolby = DolbyController.get(this);
        dolby.setEnabled(!dolby.isEnabled());
        update();
    }

    private void update() {
        Tile tile = getQsTile();
        if (tile == null) return;
        tile.setState(DolbyController.get(this).isEnabled()
                ? Tile.STATE_ACTIVE : Tile.STATE_INACTIVE);
        tile.updateTile();
    }
}
