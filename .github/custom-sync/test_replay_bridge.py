import unittest
import sync

class ReplayBridgeTests(unittest.TestCase):
    def test_exact_pin_keeps_every_original_in_order(self):
        branch, upstream, source = next(iter(sync.REPLAY_BRIDGES))
        before, after = sync.REPLAY_BRIDGES[(branch, upstream, source)]
        matches = list(sync.replay_plan(branch, upstream))
        start = matches.index((source, 'original'))
        self.assertEqual([(before, 'compatibility-before'),
                          (source, 'original'),
                          (after, 'compatibility-after')], matches[start-1:start+2])
        self.assertEqual(sync.REPLAYS[branch], [sha for sha, kind in matches if kind == 'original'])
        self.assertEqual([(sha, 'original') for sha in sync.REPLAYS[branch]],
                         list(sync.replay_plan(branch, '0' * 40)))
        self.assertEqual([], list(sync.replay_plan('main', upstream)))
