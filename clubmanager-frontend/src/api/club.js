import request from '@/utils/request'

/**
 * 获取社团列表
 */
export function getClubList(params) {
  return request({
    url: '/club/list',
    method: 'get',
    params
  })
}

/**
 * 获取社团详情
 */
export function getClubDetail(id) {
  return request({
    url: `/club/${id}`,
    method: 'get'
  })
}

/**
 * 创建社团
 */
export function createClub(data) {
  return request({
    url: '/club',
    method: 'post',
    data
  })
}

/**
 * 删除社团
 */
export function deleteClub(id) {
  return request({
    url: `/club/${id}`,
    method: 'delete'
  })
}
